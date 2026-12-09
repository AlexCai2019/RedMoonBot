package red_moon.utilties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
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
		try (FileInputStream configStream = new FileInputStream("config.properties"))
		{
			config.load(configStream);
		}
		catch (IOException e)
		{
			logger.error("Load configuration", e);
		}
	}

	public static String readConfig(String key)
	{
		return config.getProperty(key, "");
	}

	//將JSON讀入進字串
	static String buildJsonStringFromFile(String fileName)
	{
		try (InputStream fileStream = FileHandle.class.getClassLoader().getResourceAsStream(fileName)) //從resource讀取
		{
			if (fileStream != null)
				return new String(fileStream.readAllBytes(), StandardCharsets.UTF_8); //從指定的檔名中讀取全部的資料 並將這些資料做成一個字串 //讀不到

			//讀不到
			logger.warn("{} not found", fileName);
			return "{}"; //空json物件
		}
		catch (IOException e)
		{
			logger.error("Build JSON fail", e);
			return "{}";
		}
	}
}