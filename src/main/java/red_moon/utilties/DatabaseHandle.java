package red_moon.utilties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class DatabaseHandle
{
	private DatabaseHandle()
	{
		throw new AssertionError("You shall not access!");
	}

	private static final Logger logger = LoggerFactory.getLogger(DatabaseHandle.class);

	private static final String URL = FileHandle.readConfig("db.url");
	private static final String USER = FileHandle.readConfig("db.user");
	private static final String PASSWORD = FileHandle.readConfig("db.password");

	public static LocalDate readBirthday(long userID)
	{
		String sql = "SELECT birthday FROM users WHERE user_id=?;";

		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
		     PreparedStatement statement = connection.prepareStatement(sql))
		{
			statement.setLong(1, userID);
			try (ResultSet result = statement.executeQuery())
			{
				if (result.next())
				{
					Date birthday = result.getDate(1);
					if (birthday != null)
						return birthday.toLocalDate();
				}
			}
		}
		catch (SQLException e)
		{
			logger.error("讀取birthday時發生問題！", e);
		}
		return null;
	}

	public static List<Long> readTodayBirthday(LocalDate date)
	{
		String sql = "SELECT user_id FROM users WHERE birthday=?;";
		List<Long> todayBirthday = new ArrayList<>(); //所有今天生日的人

		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
		     PreparedStatement statement = connection.prepareStatement(sql))
		{
			statement.setDate(1, Date.valueOf(date)); //日期
			try (ResultSet result = statement.executeQuery())
			{
				while (result.next()) //找出所有今天生日的人
					todayBirthday.add(result.getLong(1));
			}
		}
		catch (SQLException e)
		{
			logger.error("讀取users.birthday時發生問題！", e);
		}

		return todayBirthday;
	}

	public static void writeBirthday(long userID, LocalDate date)
	{
		String sql = "UPDATE users SET birthday=? WHERE user_id=?;";

		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
		     PreparedStatement statement = connection.prepareStatement(sql))
		{
			statement.setDate(1, date == null ? null : Date.valueOf(date));
			statement.setLong(2, userID);
			statement.executeUpdate(); //執行
		}
		catch (SQLException e)
		{
			logger.error("寫入users.birthday時發生問題！", e);
		}
	}

	public static void memberEvent(long userID, boolean isJoin)
	{
		String sql = isJoin ?
				"INSERT INTO users (user_id, in_guild) VALUES (?,TRUE) ON DUPLICATE KEY UPDATE in_guild=TRUE;" :
				"UPDATE users SET in_guild=FALSE WHERE user_id=?;";

		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
		     PreparedStatement statement = connection.prepareStatement(sql))
		{
			statement.setLong(1, userID);

			statement.executeUpdate(); //執行
		}
		catch (SQLException e)
		{
			logger.error("寫入users.in_guild時發生問題！", e);
		}
	}
}