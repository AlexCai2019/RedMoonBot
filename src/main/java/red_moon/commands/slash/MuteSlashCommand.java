package red_moon.commands.slash;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.DiscordLocale;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import red_moon.utilties.JsonHandle;

import java.time.Duration;

public class MuteSlashCommand implements ISlashCommand
{
	private static final Logger logger = LoggerFactory.getLogger(MuteSlashCommand.class);

	public static final String NAME_MUTE = "mute";
	public static final String OPTION_TARGET = "target";
	public static final String OPTION_DURATION = "duration";
	public static final String OPTION_UNIT = "unit";
	public static final String OPTION_REASON = "reason";

	private static final long MAX_TIME_OUT_LENGTH_MILLIS = 1000L * 60 * 60 * 24 * Member.MAX_TIME_OUT_LENGTH;

	@Override
	public void commandProcess(SlashCommandInteractionEvent event)
	{
		Member member = event.getMember(); //使用指令的成員
		if (member == null)
		{
			event.reply("Impossible, this is required!").queue();
			return;
		}

		DiscordLocale locale = event.getUserLocale();

		Member target = event.getOption(OPTION_TARGET, OptionMapping::getAsMember); //要被禁言的目標
		if (target == null) //找不到要被禁言的成員
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.fail.no_member")).setEphemeral(true).queue();
			return;
		}

		String mention = target.getAsMention();
		if (target.hasPermission(Permission.MODERATE_MEMBERS)) //無法禁言同樣有禁言權限的人
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.fail.same_level", mention)).setEphemeral(true).queue();
			return;
		}
		if (target.isTimedOut()) //已經被禁言了
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.fail.already_muted", mention)).setEphemeral(true).queue();
			return;
		}

		double duration = event.getOption(OPTION_DURATION, 0.0, OptionMapping::getAsDouble); //時間
		String unit = event.getOption(OPTION_UNIT, "millisecond", OptionMapping::getAsString); //單位

		//不用java.util.concurrent.TimeUnit 因為它不接受浮點數
		long durationMillis = Math.round(duration * switch (unit) //將單位轉成毫秒 1000毫秒等於1秒
		{
			case "second" -> 1000;
			case "minute" -> 1000 * 60;
			case "quarter" -> 1000 * 60 * 15;
			case "hour" -> 1000 * 60 * 60;
			case "double_hour" -> 1000 * 60 * 60 * 2;
			case "day" -> 1000 * 60 * 60 * 24;
			case "week" -> 1000 * 60 * 60 * 24 * 7;
			default -> 1; //millisecond
		}); //Math.round會處理溢位

		if (durationMillis <= 0) //不能負時間
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.fail.not_positive", duration)).setEphemeral(true).queue();
			return;
		}

		if (durationMillis > MAX_TIME_OUT_LENGTH_MILLIS) //不能禁言超過28天
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.fail.too_long", Member.MAX_TIME_OUT_LENGTH)).setEphemeral(true).queue();
			return;
		}

		String unitTranslation = JsonHandle.translate(locale, "commands.slash.mute.options.unit.options." + unit);
		long unmuteUnixTime = (System.currentTimeMillis() + durationMillis) / 1000; //毫秒轉成秒

		String reason = event.getOption(OPTION_REASON, OptionMapping::getAsString); //理由
		if (reason == null) //沒有理由
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.success.without_reason", mention, duration, unitTranslation, unmuteUnixTime)).queue();
		else //有理由
			event.reply(JsonHandle.translate(locale, "commands.slash.mute.success.with_reason", mention, duration, unitTranslation, unmuteUnixTime, reason)).queue();

		target.timeoutFor(Duration.ofMillis(durationMillis)).reason(reason).queue(); //執行禁言

		logger.info("{}({}) muted {} for {} until {} because {}", member.getUser().getName(), member.getId(), mention, unitTranslation, unmuteUnixTime, reason);
	}
}