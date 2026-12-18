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
import red_moon.commands.message.QuoteMessageCommand;
import red_moon.commands.slash.BirthdaySlashCommand;
import red_moon.commands.slash.ISlashCommand;
import red_moon.commands.slash.MuteSlashCommand;
import red_moon.commands.slash.QuoteSlashCommand;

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
			Commands.slash(BirthdaySlashCommand.NAME_BIRTHDAY, "Make bot remember your birthday")
					.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.name"))
					.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.description"))
					.addSubcommands(
						new SubcommandData(BirthdaySlashCommand.SUBCOMMAND_SET, "Set your birthday")
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.description"))
							.addOptions(
								new OptionData(OptionType.INTEGER, BirthdaySlashCommand.OPTION_MONTH, "Your birth month", true, false)
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.name"))
									.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.description"))
										.addChoices(
											new Command.Choice("January", 1L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.1")),
											new Command.Choice("February", 2L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.2")),
											new Command.Choice("March", 3L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.3")),
											new Command.Choice("April", 4L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.4")),
											new Command.Choice("May", 5L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.5")),
											new Command.Choice("June", 6L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.6")),
											new Command.Choice("July", 7L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.7")),
											new Command.Choice("August", 8L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.8")),
											new Command.Choice("September", 9L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.9")),
											new Command.Choice("October", 10L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.10")),
											new Command.Choice("November", 11L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.11")),
											new Command.Choice("December", 12L)
												.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.month.choices.12"))),
								new OptionData(OptionType.INTEGER, BirthdaySlashCommand.OPTION_DATE, "Your birth date", true, true)
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.date.name"))
									.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.set.options.date.description"))),
					new SubcommandData(BirthdaySlashCommand.SUBCOMMAND_GET, "Get the birthday you set")
						.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.get.name"))
						.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.get.description")),
					new SubcommandData(BirthdaySlashCommand.SUBCOMMAND_DELETE, "Delete the birthday you set")
						.setNameLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.delete.name"))
						.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.birthday.subcommands.delete.description"))),
			Commands.slash(ISlashCommand.NAME_INVITE, "Discord server invite link")
					.setNameLocalizations(JsonHandle.getL10ns("commands.slash.invite.name"))
					.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.invite.description")),
			Commands.slash(MuteSlashCommand.NAME_MUTE, "Mute a member") //禁言
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.MODERATE_MEMBERS))
					.setContexts(InteractionContextType.GUILD)
					.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.name"))
					.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.mute.description"))
					.addOptions(
						new OptionData(OptionType.USER, MuteSlashCommand.OPTION_TARGET, "Target member that is going to be muted", true, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.target.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.target.description")),
						new OptionData(OptionType.NUMBER, MuteSlashCommand.OPTION_DURATION, "Duration of the mute penalty", true, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.duration.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.duration.description")),
						new OptionData(OptionType.STRING, MuteSlashCommand.OPTION_UNIT, "The time unit of the duration", true, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.description"))
							.addChoices(
								new Command.Choice("millisecond", "millisecond")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.millisecond")),
								new Command.Choice("second", "second")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.second")),
								new Command.Choice("minute", "minute")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.minute")),
								new Command.Choice("quarter", "quarter")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.quarter")),
								new Command.Choice("hour", "hour")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.hour")),
								new Command.Choice("double hour", "double_hour")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.double_hour")),
								new Command.Choice("day", "day")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.day")),
								new Command.Choice("week", "week")
									.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.unit.choices.week"))),
						new OptionData(OptionType.STRING, MuteSlashCommand.OPTION_REASON, "Reason of mute", false, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.reason.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.mute.options.reason.description"))),
			Commands.slash(QuoteSlashCommand.NAME_QUOTE, "Display content from a message link")
					.setContexts(InteractionContextType.GUILD)
					.setNameLocalizations(JsonHandle.getL10ns("commands.slash.quote.name"))
					.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.quote.description"))
					.addOptions(
						new OptionData(OptionType.STRING, QuoteSlashCommand.OPTION_LINK, "The link of the message", true, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.quote.options.link.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.quote.options.link.description")),
						new OptionData(OptionType.BOOLEAN, QuoteSlashCommand.OPTION_MENTION_AUTHOR, "Mention the message author or not", false, false)
							.setNameLocalizations(JsonHandle.getL10ns("commands.slash.quote.options.mention_author.name"))
							.setDescriptionLocalizations(JsonHandle.getL10ns("commands.slash.quote.options.mention_author.description"))),

			Commands.slash(ISlashCommand.NAME_SHUTDOWN, "Shut down this bot")
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR)),

			Commands.message(QuoteMessageCommand.NAME_QUOTE)
					.setNameLocalizations(JsonHandle.getL10ns("commands.message.quote.name"))
		};
	}
}