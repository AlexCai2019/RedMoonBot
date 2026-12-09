package red_moon.utilties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class FileHandle
{
	private static final Logger logger = LoggerFactory.getLogger(FileHandle.class);

	private static final Properties config = new Properties();

	private FileHandle()
	{
		throw new AssertionError("You shall not access!");
	}

	static
	{
		try (InputStream configStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("config.properties")) //從resource讀取
		{
			config.load(configStream);
		}
		catch (IOException e)
		{
			logger.error("Read properties", e);
		}
	}

	public static String readConfig(String key)
	{
		return config.getProperty(key, "");
	}

	//將JSON讀入進字串
	static String buildJsonStringFromFile(String fileName)
	{
		try (InputStream fileStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName)) //從resource讀取
		{
			if (fileStream == null) //讀不到
				return "{}"; //空json物件
			else
				return new String(fileStream.readAllBytes(), StandardCharsets.UTF_8); //從指定的檔名中讀取全部的資料 並將這些資料做成一個字串
		}
		catch (IOException e)
		{
			logger.error("Build JSON fail", e);
			return "{}";
		}
	}
}