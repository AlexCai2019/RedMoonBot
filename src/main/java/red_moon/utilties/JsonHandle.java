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
		en_us = new JSONObject(FileHandle.buildJsonStringFromFile("lang/en_us.json"));
		JSONObject zh_tw = new JSONObject(FileHandle.buildJsonStringFromFile("lang/zh_tw.json"));
		JSONObject ja = new JSONObject(FileHandle.buildJsonStringFromFile("lang/ja.json"));

		translation = Map.of(DiscordLocale.CHINESE_TAIWAN, zh_tw, DiscordLocale.JAPANESE, ja); //存成map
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