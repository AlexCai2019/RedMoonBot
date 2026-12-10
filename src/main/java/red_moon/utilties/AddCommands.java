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
import net.dv8tion.jda.api.interactions.commands.build.SubcommandData;
import red_moon.commands.BirthdayCommand;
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
			Commands.slash(BirthdayCommand.NAME_BIRTHDAY, "Make bot remember your birthday")
					.setNameLocalizations(getTranslation("commands.birthday.name"))
					.setDescriptionLocalizations(getTranslation("commands.birthday.description"))
					.addSubcommands(
						new SubcommandData(BirthdayCommand.SUBCOMMAND_SET, "Set your birthday")
							.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.name"))
							.setDescriptionLocalizations(getTranslation("commands.birthday.subcommands.set.description"))
							.addOptions(
								new OptionData(OptionType.INTEGER, BirthdayCommand.ARG_MONTH, "Your birth month", true, false)
									.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.name"))
									.setDescriptionLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.description"))
										.addChoices(
											new Command.Choice("January", 1L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.1")),
											new Command.Choice("February", 2L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.2")),
											new Command.Choice("March", 3L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.3")),
											new Command.Choice("April", 4L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.4")),
											new Command.Choice("May", 5L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.5")),
											new Command.Choice("June", 6L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.6")),
											new Command.Choice("July", 7L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.7")),
											new Command.Choice("August", 8L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.8")),
											new Command.Choice("September", 9L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.9")),
											new Command.Choice("October", 10L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.10")),
											new Command.Choice("November", 11L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.11")),
											new Command.Choice("December", 12L)
												.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.month.12"))),
								new OptionData(OptionType.INTEGER, BirthdayCommand.ARG_DATE, "Your birth date", true, true)
									.setNameLocalizations(getTranslation("commands.birthday.subcommands.set.args.date.name"))
									.setDescriptionLocalizations(getTranslation("commands.birthday.subcommands.set.args.date.description")))
			),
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
								new Command.Choice("millisecond", "millisecond")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.millisecond")),
								new Command.Choice("second", "second")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.second")),
								new Command.Choice("minute", "minute")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.minute")),
								new Command.Choice("quarter", "quarter")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.quarter")),
								new Command.Choice("hour", "hour")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.hour")),
								new Command.Choice("double Hour", "double_hour")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.double_hour")),
								new Command.Choice("day", "day")
									.setNameLocalizations(getTranslation("commands.mute.args.unit.options.day")),
								new Command.Choice("week", "week")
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