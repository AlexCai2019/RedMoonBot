package red_moon.commands.slash;

import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.middleman.GuildMessageChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.exceptions.ErrorHandler;
import net.dv8tion.jda.api.interactions.DiscordLocale;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.requests.ErrorResponse;
import net.dv8tion.jda.api.requests.restaction.WebhookMessageCreateAction;
import red_moon.methods.IQuotable;
import red_moon.utilties.Constants;
import red_moon.utilties.JsonHandle;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class QuoteSlashCommand implements ISlashCommand, IQuotable
{
	public static final String NAME_QUOTE = "quote";
	public static final String OPTION_LINK = "link";
	public static final String OPTION_MENTION_AUTHOR = "mention_author";

	private final Pattern ordinaryPattern = Pattern.compile("https://discord\\.com/channels/" + Constants.RED_MOON_SERVER_ID + "/(\\d+/\\d+)");
	private final Pattern canaryPattern = Pattern.compile("https://canary\\.discord\\.com/channels/" + Constants.RED_MOON_SERVER_ID + "/(\\d+/\\d+)");

	@Override
	public void commandProcess(SlashCommandInteractionEvent event)
	{
		DiscordLocale locale = event.getUserLocale();
		String link = event.getOption(OPTION_LINK, "", OptionMapping::getAsString); //輸入的連結
		Matcher ordinaryMatcher = ordinaryPattern.matcher(link);
		Matcher canaryMatcher = canaryPattern.matcher(link);
		Matcher successMatcher;
		if (ordinaryMatcher.find()) //必須是有效的訊息連結
			successMatcher = ordinaryMatcher;
		else if (canaryMatcher.find())
			successMatcher = canaryMatcher;
		else
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.quote.fail.invalid_link", link)).setEphemeral(true).queue();
			return;
		}

		//從群組中取得頻道
		Guild guild = event.getGuild(); //先從event.getGuild()找
		Guild redMoonServer;
		if (guild == null || guild.getIdLong() != Constants.RED_MOON_SERVER_ID) //找不到
			redMoonServer = event.getJDA().getGuildById(Constants.RED_MOON_SERVER_ID); //用JDA去找
		else
			redMoonServer = guild; //直接就是
		if (redMoonServer == null) //找不到群組
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.quote.fail.no_guild")).setEphemeral(true).queue();
			return;
		}

		//獲取頻道和訊息的ID
		String[] numbersInLink = successMatcher.group(1).split("/");
		//舉例 https://discord.com/channels/934514771196280832/935402862018723911/935432183072555058
		//numbersInLink[0] = "935402862018723911";
		//numbersInLink[1] = "935432183072555058";

		//獲取訊息內的頻道 注意ID是String 與慣例的long不同
		GuildMessageChannel linkChannel = redMoonServer.getChannelById(GuildMessageChannel.class, numbersInLink[0]);
		if (linkChannel == null) //找不到訊息內的頻道
		{
			event.reply(JsonHandle.translate(locale, "commands.slash.quote.fail.no_channel", numbersInLink[0])).setEphemeral(true).queue();
			return;
		}

		event.deferReply().queue(); //延後回覆
		//從頻道中取得訊息 注意ID是String 與慣例的long不同
		linkChannel.retrieveMessageById(numbersInLink[1]).queue(message ->
		{
			//提及訊息作者 vs 不提及訊息作者
			WebhookMessageCreateAction<Message> messageAction;
			if (event.getOption(OPTION_MENTION_AUTHOR, Boolean.FALSE, OptionMapping::getAsBoolean)) //要tag訊息作者
				messageAction = event.getHook()
						.sendMessage(JsonHandle.translate(locale, "commands.slash.quote.success.mention", event.getUser().getEffectiveName(), message.getAuthor().getAsMention()))
						.addEmbeds(quoteMessage(message));
			else
				messageAction = event.getHook().sendMessageEmbeds(quoteMessage(message));

			//加上跳到訊息的按鈕
			messageAction.addComponents(ActionRow.of(Button.link(message.getJumpUrl(), JsonHandle.translate(locale, "commands.slash.quote.success.jump_link")))).queue();
		}, new ErrorHandler().handle(ErrorResponse.UNKNOWN_MESSAGE, _ -> event.getHook().sendMessage(JsonHandle.translate(locale, "commands.slash.quote.fail.no_message", link)).setEphemeral(true).queue()));
	}
}