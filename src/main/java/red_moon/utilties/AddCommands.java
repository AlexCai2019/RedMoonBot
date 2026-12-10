package red_moon.utilties;

import net.dv8tion.jda.api.Permission;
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
					.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.name"))
					.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.birthday.description"))
					.addSubcommands(
						new SubcommandData(BirthdayCommand.SUBCOMMAND_SET, "Set your birthday")
							.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.name"))
							.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.description"))
							.addOptions(
								new OptionData(OptionType.INTEGER, BirthdayCommand.ARG_MONTH, "Your birth month", true, false)
									.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.name"))
									.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.description"))
										.addChoices(
											new Command.Choice("January", 1L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.1")),
											new Command.Choice("February", 2L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.2")),
											new Command.Choice("March", 3L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.3")),
											new Command.Choice("April", 4L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.4")),
											new Command.Choice("May", 5L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.5")),
											new Command.Choice("June", 6L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.6")),
											new Command.Choice("July", 7L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.7")),
											new Command.Choice("August", 8L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.8")),
											new Command.Choice("September", 9L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.9")),
											new Command.Choice("October", 10L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.10")),
											new Command.Choice("November", 11L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.11")),
											new Command.Choice("December", 12L)
												.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.month.choices.12"))),
								new OptionData(OptionType.INTEGER, BirthdayCommand.ARG_DATE, "Your birth date", true, true)
									.setNameLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.date.name"))
									.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.birthday.subcommands.set.options.date.description"))),
					new SubcommandData(BirthdayCommand.SUBCOMMAND_DELETE, "Delete your birthday")
			),
			Commands.slash(ICommand.NAME_INVITE, "Discord server invite link")
					.setNameLocalizations(JsonHandle.getLocalizations("commands.invite.name"))
					.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.invite.description")),
			Commands.slash(MuteCommand.NAME_MUTE, "Mute a member") //禁言
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.MODERATE_MEMBERS))
					.setContexts(InteractionContextType.GUILD)
					.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.name"))
					.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.mute.description"))
					.addOptions(
						new OptionData(OptionType.USER, MuteCommand.ARG_TARGET, "Target member that is going to be muted", true, false)
							.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.target.name"))
							.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.mute.options.target.description")),
						new OptionData(OptionType.NUMBER, MuteCommand.ARG_DURATION, "Duration of the mute penalty", true, false)
							.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.duration.name"))
							.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.mute.options.duration.description")),
						new OptionData(OptionType.STRING, MuteCommand.ARG_UNIT, "The time unit of the duration", true, false)
							.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.name"))
							.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.description"))
							.addChoices(
								new Command.Choice("millisecond", "millisecond")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.millisecond")),
								new Command.Choice("second", "second")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.second")),
								new Command.Choice("minute", "minute")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.minute")),
								new Command.Choice("quarter", "quarter")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.quarter")),
								new Command.Choice("hour", "hour")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.hour")),
								new Command.Choice("double Hour", "double_hour")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.double_hour")),
								new Command.Choice("day", "day")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.day")),
								new Command.Choice("week", "week")
									.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.unit.choices.week"))),
						new OptionData(OptionType.STRING, MuteCommand.ARG_REASON, "Reason of mute", false, false)
							.setNameLocalizations(JsonHandle.getLocalizations("commands.mute.options.reason.name"))
							.setDescriptionLocalizations(JsonHandle.getLocalizations("commands.mute.options.reason.description"))),

			Commands.slash(ICommand.NAME_SHUTDOWN, "Shut down this bot")
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR))
		};
	}
}