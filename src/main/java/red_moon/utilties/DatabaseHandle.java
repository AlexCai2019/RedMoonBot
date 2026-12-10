package red_moon.utilties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDate;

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
}