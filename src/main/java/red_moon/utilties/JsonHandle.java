package red_moon.utilties;

import net.dv8tion.jda.api.interactions.DiscordLocale;
import org.json.JSONObject;

import java.util.Map;

public final class JsonHandle
{
	private JsonHandle()
	{
		throw new AssertionError("You shall not access!");
	}

	private static final Map<DiscordLocale, JSONObject> translation;
	private static final JSONObject en_us;

	static
	{
		translation = Map.of(
				DiscordLocale.CHINESE_TAIWAN, new JSONObject(FileHandle.buildJsonStringFromFile("lang/zh-TW.json")),
				DiscordLocale.ENGLISH_UK, new JSONObject(FileHandle.buildJsonStringFromFile("lang/en-GB.json")),
				DiscordLocale.ENGLISH_US, en_us = new JSONObject(FileHandle.buildJsonStringFromFile("lang/en-US.json")),
				DiscordLocale.JAPANESE, new JSONObject(FileHandle.buildJsonStringFromFile("lang/ja.json"))); //存成map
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