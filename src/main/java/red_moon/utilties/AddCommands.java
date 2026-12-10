package red_moon.utilties;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.interactions.DiscordLocale;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.Command;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import red_moon.commands.ICommand;
import red_moon.commands.MuteCommand;

import java.util.EnumMap;
import java.util.Map;

public final class AddCommands
{
	private AddCommands()
	{
		throw new AssertionError("You shall not access!");
	}

	public static CommandData[] commandData()
	{
		return new CommandData[]
		{
			Commands.slash(ICommand.NAME_INVITE, "Discord server invite link")
					.setNameLocalizations(getTranslation("commands.invite.name"))
					.setDescriptionLocalizations(getTranslation("commands.invite.description")),
			Commands.slash(MuteCommand.NAME_MUTE, "Mute a member") //禁言
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.MODERATE_MEMBERS))
					.setContexts(InteractionContextType.GUILD)
					.setNameLocalizations(getTranslation("commands.mute.name"))
					.setDescriptionLocalizations(getTranslation("commands.mute.description"))
					.addOptions(
						new OptionData(OptionType.USER, MuteCommand.ARG_TARGET, "Target member that is going to be muted", true, false)
							.setNameLocalizations(getTranslation("commands.mute.args.target.name"))
							.setDescriptionLocalizations(getTranslation("commands.mute.args.target.description")),
						new OptionData(OptionType.NUMBER, MuteCommand.ARG_DURATION, "Duration of the mute penalty", true, false)
							.setNameLocalizations(getTranslation("commands.mute.args.duration.name"))
							.setDescriptionLocalizations(getTranslation("commands.mute.args.duration.description")),
						new OptionData(OptionType.STRING, MuteCommand.ARG_UNIT, "The time unit of the duration", true, false)
							.setNameLocalizations(getTranslation("commands.mute.args.unit.name"))
							.setDescriptionLocalizations(getTranslation("commands.mute.args.unit.description"))
							.addChoices(
								new Command.Choice("Millisecond", "millisecond")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.millisecond")),
								new Command.Choice("Second", "second")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.second")),
								new Command.Choice("Minute", "minute")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.minute")),
								new Command.Choice("Quarter", "quarter")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.quarter")),
								new Command.Choice("Hour", "hour")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.hour")),
								new Command.Choice("Double Hour", "double_hour")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.double_hour")),
								new Command.Choice("Day", "day")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.day")),
								new Command.Choice("Week", "week")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.week"))),
						new OptionData(OptionType.STRING, MuteCommand.ARG_REASON, "Reason of mute", false, false)
							.setNameLocalizations(getTranslation("commands.mute.args.reason.name"))
							.setDescriptionLocalizations(getTranslation("commands.mute.args.reason.description"))),

			Commands.slash(ICommand.NAME_SHUTDOWN, "Shut down this bot")
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR))
		};
	}

	private static Map<DiscordLocale, String> getTranslation(String key)
	{
		Map<DiscordLocale, String> translation = new EnumMap<>(DiscordLocale.class); //要回傳的map
		for (DiscordLocale lang : JsonHandle.LANGUAGES) //走訪所有語言
			translation.put(lang, JsonHandle.translate(lang, key)); //去json尋找key
		return translation; //回傳
	}
}