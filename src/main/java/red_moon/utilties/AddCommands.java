package red_moon.utilties;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.Command;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import red_moon.commands.ICommand;
import red_moon.commands.MuteCommand;

import static net.dv8tion.jda.api.interactions.DiscordLocale.*;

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
			Commands.slash(ICommand.NAME_INVITE, "Discord invite link"),
			Commands.slash(MuteCommand.NAME_MUTE, "Mute a member") //禁言
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.MODERATE_MEMBERS))
					.setContexts(InteractionContextType.GUILD)
					.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.name"))
					.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.name"))
					.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.name"))
					.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.name"))
					.setDescriptionLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.description"))
					.setDescriptionLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.description"))
					.setDescriptionLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.description"))
					.setDescriptionLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.description"))
					.addOptions(
						new OptionData(OptionType.USER, MuteCommand.ARG_TARGET, "Target member that is going to be muted", true, false)
							.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.target.name"))
							.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.target.name"))
							.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.target.name"))
							.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.target.name"))
							.setDescriptionLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.target.description"))
							.setDescriptionLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.target.description"))
							.setDescriptionLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.target.description"))
							.setDescriptionLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.target.description")),
						new OptionData(OptionType.NUMBER, MuteCommand.ARG_DURATION, "Duration of the mute penalty", true, false)
							.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.duration.name"))
							.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.duration.name"))
							.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.duration.name"))
							.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.duration.name"))
							.setDescriptionLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.duration.description"))
							.setDescriptionLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.duration.description"))
							.setDescriptionLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.duration.description"))
							.setDescriptionLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.duration.description")),
						new OptionData(OptionType.STRING, MuteCommand.ARG_UNIT, "The time unit of the duration", true, false)
							.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.name"))
							.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.name"))
							.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.name"))
							.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.name"))
							.setDescriptionLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.description"))
							.setDescriptionLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.description"))
							.setDescriptionLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.description"))
							.setDescriptionLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.description"))
							.addChoices(
								new Command.Choice("Millisecond", "millisecond")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.millisecond"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.millisecond"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.millisecond"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.millisecond")),
								new Command.Choice("Second", "second")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.second"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.second"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.second"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.second")),
								new Command.Choice("Minute", "minute")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.minute"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.minute"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.minute"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.minute")),
								new Command.Choice("Quarter", "quarter")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.quarter"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.quarter"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.quarter"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.quarter")),
								new Command.Choice("Hour", "hour")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.hour"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.hour"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.hour"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.hour")),
								new Command.Choice("Double Hour", "double_hour")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.double_hour"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.double_hour"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.double_hour"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.double_hour")),
								new Command.Choice("Day", "day")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.day"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.day"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.day"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.day")),
								new Command.Choice("Week", "week")
									.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.unit.options.week"))
									.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.unit.options.week"))
									.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.unit.options.week"))
									.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.unit.options.week"))),
						new OptionData(OptionType.STRING, MuteCommand.ARG_REASON, "Reason of mute", false, false)
							.setNameLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.reason.name"))
							.setNameLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.reason.name"))
							.setNameLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.reason.name"))
							.setNameLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.reason.name"))
							.setDescriptionLocalization(CHINESE_TAIWAN, JsonHandle.translate(CHINESE_TAIWAN, "commands.mute.args.reason.description"))
							.setDescriptionLocalization(ENGLISH_UK, JsonHandle.translate(ENGLISH_UK, "commands.mute.args.reason.description"))
							.setDescriptionLocalization(ENGLISH_US, JsonHandle.translate(ENGLISH_US, "commands.mute.args.reason.description"))
							.setDescriptionLocalization(JAPANESE, JsonHandle.translate(JAPANESE, "commands.mute.args.reason.description"))),

			Commands.slash(ICommand.NAME_SHUTDOWN, "Shut down this bot")
					.setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR))
		};
	}
}