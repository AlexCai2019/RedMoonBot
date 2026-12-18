package red_moon.commands.message;

import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.interaction.command.MessageContextInteractionEvent;
import red_moon.methods.IQuotable;
import red_moon.utilties.JsonHandle;

public class QuoteMessageCommand implements IMessageCommand, IQuotable
{
	public static final String NAME_QUOTE = "Quote";

	@Override
	public void commandProcess(MessageContextInteractionEvent event)
	{
		Message message = event.getTarget();
		event.replyEmbeds(quoteMessage(message)) //訊息送去quote
				.addComponents(ActionRow.of(Button.link(message.getJumpUrl(), JsonHandle.translate(event.getUserLocale(), "commands.message.quote.success.jump_link"))))
				.queue();
	}
}