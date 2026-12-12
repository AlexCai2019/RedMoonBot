package red_moon.events;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.events.session.ShutdownEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import red_moon.utilties.Constants;
import red_moon.utilties.DatabaseHandle;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class SessionEvent extends ListenerAdapter
{
	private static final Logger logger = LoggerFactory.getLogger(SessionEvent.class);

	//https://stackoverflow.com/questions/65984126
	private final ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
	private ScheduledFuture<?> everyDay;

	@Override
	public void onReady(ReadyEvent event)
	{
		if (everyDay != null && !everyDay.isCancelled()) //如果發生任何事故導致中斷了 或許onReady會再呼叫一次
		{
			logger.info("restart");
			return;
		}

		JDA jda = event.getJDA();
		ZoneId utc8 = ZoneId.of("UTC-8"); //時區
		LocalDateTime now = LocalDateTime.now(utc8); //現在
		LocalDateTime start = now.withHour(0).withMinute(0).withSecond(0).plusDays(1); //明天凌晨12點
		everyDay = executorService.scheduleAtFixedRate(() -> //每天執行一次
		{
			LocalDate today = LocalDate.now(utc8);
			List<Long> birthdayMembersID = DatabaseHandle.readTodayBirthday(LocalDate.of(2000, today.getMonthValue(), today.getDayOfMonth())); //今天生日的成員們的ID
			if (birthdayMembersID.isEmpty()) //今天沒有人生日
				return;

			TextChannel lobbyChannel = jda.getTextChannelById(Constants.MAIN_CHAT_CHANNEL_ID); //中文聊天專區
			if (lobbyChannel == null) //找不到中文聊天專區
				return;

			for (long birthdayMemberID : birthdayMembersID)
				lobbyChannel.sendMessage("今天是 <@" + Long.toUnsignedString(birthdayMemberID, 10) + "> 的生日！").queue();
			lobbyChannel.sendMessage("生日快樂！").queueAfter(5, TimeUnit.SECONDS);
		}, Duration.between(now, start).getSeconds(), 60 * 60 * 24, TimeUnit.SECONDS); //從明天開始

		logger.info("online");
	}

	@Override
	public void onShutdown(ShutdownEvent event)
	{
		everyDay.cancel(true);
		executorService.shutdown();
		logger.info("offline");
	}
}