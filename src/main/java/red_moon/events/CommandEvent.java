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
	private final Map<String, ICommand> commands = HashMap.newHashMap(1);

	public CommandEvent()
	{
		commands.put(MuteCommand.NAME_MUTE, new MuteCommand());
	}

	@Override
	public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event)
	{
		commands.getOrDefault(event.getName(), _ -> {}).commandProcess(event);
	}
}