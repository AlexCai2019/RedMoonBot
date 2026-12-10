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

	private static final DiscordLocale[] LANGUAGES =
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

	//cache
	private static DiscordLocale previousLang;
	private static JSONObject previousJson;

	static
	{
		for (DiscordLocale lang : LANGUAGES) //每一種語言都去找
			translation.put(lang, new JSONObject(FileHandle.buildJsonStringFromFile("lang/" + lang.getLocale() + ".json"))); //存成map
		previousJson = en_us = translation.getOrDefault(DiscordLocale.ENGLISH_US, new JSONObject()); //en_us是預設 但找不到就變成空的
		previousLang = DiscordLocale.ENGLISH_US;
	}

	public static String translate(DiscordLocale lang, String key)
	{
		if (lang != previousLang) //使用者變了
			previousJson = translation.getOrDefault(previousLang = lang, en_us); //更新cache
		return previousJson.optString(key, ""); //取得翻譯obj內的value
	}

	public static String translate(DiscordLocale lang, String key, Object... withs)
	{
		if (lang != previousLang) //使用者變了
			previousJson = translation.getOrDefault(previousLang = lang, en_us); //更新cache
		return previousJson.optString(key, "").formatted(withs); //取得翻譯obj內的value 然後format
	}

	static Map<DiscordLocale, String> getLocalizations(String key)
	{
		Map<DiscordLocale, String> localizations = new EnumMap<>(DiscordLocale.class); //要回傳的map
		for (Map.Entry<DiscordLocale, JSONObject> entry : translation.entrySet()) //走訪所有語言
			localizations.put(entry.getKey(), entry.getValue().optString(key, "")); //去json尋找key
		return localizations; //回傳
	}
}