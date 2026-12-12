package red_moon.events;

import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import red_moon.commands.BirthdayCommand;
import red_moon.commands.ICommand;
import red_moon.commands.MuteCommand;
import red_moon.commands.QuoteCommand;
import red_moon.utilties.Constants;

import java.util.HashMap;
import java.util.Map;

public class CommandEvent extends ListenerAdapter
{
	private static final Logger logger = LoggerFactory.getLogger(CommandEvent.class);

	private final Map<String, ICommand> commands = HashMap.newHashMap(5);

	public CommandEvent()
	{
		commands.put(BirthdayCommand.NAME_BIRTHDAY, new BirthdayCommand());
		commands.put(ICommand.NAME_INVITE, event -> event.reply("https://discord.com/invite/xyWXQXDdjE").queue());
		commands.put(MuteCommand.NAME_MUTE, new MuteCommand());
		commands.put(QuoteCommand.NAME_QUOTE, new QuoteCommand());
		commands.put(ICommand.NAME_SHUTDOWN, event ->
		{
			if (event.getUser().getIdLong() == Constants.AC_ID)
				event.reply("Bye").queue(hook -> hook.getJDA().shutdown());
			else
				event.reply("You can't do this!").setEphemeral(true).queue();
		});
	}

	@Override
	public void onSlashCommandInteraction(SlashCommandInteractionEvent event)
	{
		String commandName = event.getName();
		commands.getOrDefault(commandName, _ -> {}).commandProcess(event);
		User user = event.getUser();
		logger.info("{}({}) /{} {} {}", user.getName(), user.getId(), commandName, event.getSubcommandName(), event.getOptions());
	}
}