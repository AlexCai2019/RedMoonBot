package red_moon.commands.slash;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public interface ICommand
{
	String NAME_INVITE = "invite";
	String NAME_SHUTDOWN = "shutdown";

	void commandProcess(SlashCommandInteractionEvent event);
}