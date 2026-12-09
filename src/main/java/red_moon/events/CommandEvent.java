package red_moon.events;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;
import red_moon.commands.ICommand;
import red_moon.commands.MuteCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandEvent extends ListenerAdapter
{
	private final Map<String, ICommand> commands = HashMap.newHashMap(3);

	public CommandEvent()
	{
		commands.put(ICommand.NAME_INVITE, event -> event.reply("https://discord.com/invite/xyWXQXDdjE").queue());
		commands.put(MuteCommand.NAME_MUTE, new MuteCommand());
		commands.put(ICommand.NAME_SHUTDOWN, event ->
		{
			if (event.getUser().getIdLong() == 355953951469731842L)
				event.reply("Bye").queue(hook -> hook.getJDA().shutdown());
			else
				event.reply("You can't do this!").setEphemeral(true).queue();
		});
	}

	@Override
	public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event)
	{
		commands.getOrDefault(event.getName(), _ -> {}).commandProcess(event);
	}
}