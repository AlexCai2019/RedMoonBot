package red_moon;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.MemberCachePolicy;
import red_moon.events.CommandEvent;
import red_moon.events.CompleteEvent;
import red_moon.events.JoinEvent;
import red_moon.events.SessionEvent;
import red_moon.utilties.AddCommands;
import red_moon.utilties.FileHandle;

public class Main
{
	private static JDA jda;
	public static JDA getJDA()
	{
		return jda;
	}

	public static void main(String[] args) throws InterruptedException
	{
		jda = JDABuilder.createDefault(FileHandle.readConfig("token"))
				.addEventListeners(new CommandEvent(), new CompleteEvent(), new JoinEvent(), new SessionEvent())
				.enableIntents(GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS) //機器人可讀取訊息和查看伺服器成員
				.setMemberCachePolicy(MemberCachePolicy.ALL)
				.setActivity(Activity.customStatus("月哥超級帥")) //自訂狀態
				.build();

		jda.updateCommands()
			.addCommands(AddCommands.commandData())
			.queue(); //添加指令

		jda.awaitReady();
	}
}