package red_moon.utilties;

import net.dv8tion.jda.api.interactions.DiscordLocale;
import org.json.JSONObject;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

public final class JsonHandle
{
	private JsonHandle()
	{
		throw new AssertionError("You shall not access!");
	}

	private static final Map<DiscordLocale, JSONObject> translation = new EnumMap<>(DiscordLocale.class);
	private static final Set<Map.Entry<DiscordLocale, JSONObject>> translationEntries;
	private static final JSONObject en_us = new JSONObject(FileHandle.buildJsonStringFromFile("lang/en-US.json")); //作為預設

	//cache 預設是en_us
	private static DiscordLocale previousLang = DiscordLocale.ENGLISH_US;
	private static JSONObject previousJson = en_us;

	static
	{
		//存成map
		translation.put(DiscordLocale.CHINESE_CHINA, new JSONObject(FileHandle.buildJsonStringFromFile("lang/zh-CN.json")));
		translation.put(DiscordLocale.CHINESE_TAIWAN, new JSONObject(FileHandle.buildJsonStringFromFile("lang/zh-TW.json")));
		translation.put(DiscordLocale.ENGLISH_UK, new JSONObject(FileHandle.buildJsonStringFromFile("lang/en-GB.json")));
		translation.put(DiscordLocale.ENGLISH_US, en_us);
		translation.put(DiscordLocale.GERMAN, new JSONObject(FileHandle.buildJsonStringFromFile("lang/de.json")));
		translation.put(DiscordLocale.JAPANESE, new JSONObject(FileHandle.buildJsonStringFromFile("lang/ja.json")));
		translationEntries = translation.entrySet();
	}

	public static String translate(DiscordLocale lang, String key)
	{
		if (lang != previousLang) //使用者變了
			previousJson = translation.getOrDefault(previousLang = lang, en_us); //更新cache
		return previousJson.optString(key, key); //取得翻譯obj內的value 找不到就回傳translation key
	}

	public static String translate(DiscordLocale lang, String key, Object... withs)
	{
		if (lang != previousLang) //使用者變了
			previousJson = translation.getOrDefault(previousLang = lang, en_us); //更新cache
		return previousJson.optString(key, key).formatted(withs); //取得翻譯obj內的value 找不到就用translation key 然後format
	}

	static Map<DiscordLocale, String> getL10ns(String key)
	{
		Map<DiscordLocale, String> localizations = new EnumMap<>(DiscordLocale.class); //要回傳的map
		for (Map.Entry<DiscordLocale, JSONObject> entry : translationEntries) //走訪所有語言
			localizations.put(entry.getKey(), entry.getValue().optString(key, "")); //去json尋找key
		return localizations; //回傳
	}
}