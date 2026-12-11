package red_moon.events;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.events.guild.member.GuildMemberJoinEvent;
import net.dv8tion.jda.api.events.guild.member.GuildMemberRemoveEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import red_moon.utilties.Constants;
import red_moon.utilties.DatabaseHandle;

public class JoinEvent extends ListenerAdapter
{
	@Override
	public void onGuildMemberJoin(GuildMemberJoinEvent event)
	{
		Guild guild = event.getGuild();
		if (guild.getIdLong() == Constants.RED_MOON_SERVER_ID) //是紅月的群
			DatabaseHandle.memberEvent(event.getUser().getIdLong(), true);
	}

	@Override
	public void onGuildMemberRemove(GuildMemberRemoveEvent event)
	{
		Guild guild = event.getGuild();
		if (guild.getIdLong() == Constants.RED_MOON_SERVER_ID) //是紅月的群
			DatabaseHandle.memberEvent(event.getUser().getIdLong(), false);
	}
}