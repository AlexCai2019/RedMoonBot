package red_moon.commands.message;

import net.dv8tion.jda.api.events.interaction.command.MessageContextInteractionEvent;

public interface IMessageCommand
{
	void commandProcess(MessageContextInteractionEvent event);
}