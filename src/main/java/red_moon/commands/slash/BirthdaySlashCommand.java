package red_moon.commands.slash;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.DiscordLocale;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import red_moon.utilties.DatabaseHandle;
import red_moon.utilties.JsonHandle;

import java.time.LocalDate;

public class BirthdaySlashCommand implements ISlashCommand
{
	public static final String NAME_BIRTHDAY = "birthday";
	public static final String SUBCOMMAND_SET = "set";
	public static final String SUBCOMMAND_GET = "get";
	public static final String SUBCOMMAND_DELETE = "delete";
	public static final String OPTION_MONTH = "month";
	public static final String OPTION_DATE = "date";

	private final ISlashCommand setSubcommand = new SetSubcommand();
	private final ISlashCommand getSubcommand = event ->
	{
		event.deferReply().queue(); //因為要用db 所以延後回覆
		DiscordLocale locale = event.getUserLocale();
		LocalDate birthday = DatabaseHandle.readBirthday(event.getUser().getIdLong());
		if (birthday == null) //沒設定
		{
			event.getHook()
				.sendMessage(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.get.fail"))
				.setEphemeral(true)
				.queue();
			return;
		}

		//有設定
		String month = JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.month.choices." + birthday.getMonthValue());
		String date = JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.date.choices." + birthday.getDayOfMonth());
		event.getHook()
			.sendMessage(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.get.success", month, date))
			.queue();
	};
	private final ISlashCommand deleteSubcommand = event ->
	{
		event.reply(JsonHandle.translate(event.getUserLocale(), "commands.slash.birthday.subcommands.delete.success")).queue();
		DatabaseHandle.writeBirthday(event.getUser().getIdLong(), null); //讓資料庫忘記它
	};

	@Override
	public void commandProcess(SlashCommandInteractionEvent event)
	{
		//選擇並執行子指令
		(switch (event.getSubcommandName())
		{
			case SUBCOMMAND_SET -> setSubcommand;
			case SUBCOMMAND_GET -> getSubcommand;
			case null, default -> deleteSubcommand;
		}).commandProcess(event);
	}

	private static class SetSubcommand implements ISlashCommand
	{
		@Override
		public void commandProcess(SlashCommandInteractionEvent event)
		{
			DiscordLocale locale = event.getUserLocale();
			int month = event.getOption(OPTION_MONTH, 1, OptionMapping::getAsInt); //月
			int date = event.getOption(OPTION_DATE, 1, OptionMapping::getAsInt); //日

			if (month < 1 || month > 12) //月份不在1 ~ 12的區間
			{
				event.reply(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.fail.wrong_month", month)).setEphemeral(true).queue();
				return;
			}

			if (date < 1 || date > 31) //日期不在1 ~ 31的區間
			{
				event.reply(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.fail.wrong_date", date)).setEphemeral(true).queue();
				return;
			}

			if (switch (month) //如果日期對不上月份 例如2月30日、4月31日等
			{
				case 4, 6, 9, 11 -> date == 31; //小月不得超過30

				case 2 -> date > 29; //2月不得超過29

				default -> false; //因為前面已經檢查過31了 所以大月是不會錯的
			})
			{
				event.reply(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.fail.wrong_date_in_month",
						JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.month.choices." + month),
						JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.date.choices." + date))).setEphemeral(true).queue();
				return;
			}

			//成功
			event.reply(JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.success",
					JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.month.choices." + month),
					JsonHandle.translate(locale, "commands.slash.birthday.subcommands.set.options.date.choices." + date))).queue();
			DatabaseHandle.writeBirthday(event.getUser().getIdLong(), LocalDate.of(2000, month, date)); //讓資料庫記得它 年份固定為2000 這樣可以處理2/29
		}
	}
}