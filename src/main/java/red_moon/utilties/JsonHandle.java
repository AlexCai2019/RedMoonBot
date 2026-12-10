package red_moon.utilties;

import net.dv8tion.jda.api.interactions.DiscordLocale;
import org.json.JSONObject;

import java.util.EnumMap;
import java.util.Map;

public final class JsonHandle
{
	private JsonHandle()
	{
		throw new AssertionError("You shall not access!");
	}

	static DiscordLocale[] LANGUAGES =
	{
		DiscordLocale.CHINESE_CHINA, //簡體中文
		DiscordLocale.CHINESE_TAIWAN, //繁體中文
		DiscordLocale.ENGLISH_UK, //英式英文
		DiscordLocale.ENGLISH_US, //美式英文
		DiscordLocale.GERMAN, //德文
		DiscordLocale.JAPANESE //日文
	};
	private static final Map<DiscordLocale, JSONObject> translation = new EnumMap<>(DiscordLocale.class);
	private static final JSONObject en_us; //作為預設

	static
	{
		for (DiscordLocale lang : LANGUAGES) //每一種語言都去找
			translation.put(lang, new JSONObject(FileHandle.buildJsonStringFromFile("lang/" + lang.getLocale() + ".json"))); //存成map
		en_us = translation.getOrDefault(DiscordLocale.ENGLISH_US, new JSONObject()); //en_us是預設 但找不到就變成空的
	}

	public static String translate(DiscordLocale lang, String key)
	{
		return translation.getOrDefault(lang, en_us).optString(key, ""); //取得翻譯obj 再取得value
	}

	public static String translate(DiscordLocale lang, String key, Object... withs)
	{
		return translation.getOrDefault(lang, en_us).optString(key, "").formatted(withs); //取得翻譯obj 再取得value 最後format
	}
}