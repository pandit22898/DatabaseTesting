import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class jdbcConnection {

	public static void main(String[] args) throws SQLException {
		String host = "localhost";
		String port = "3306";
		String user = null;
		String pwd = null;
		
		System.setProperty("webdriver.chrome.driver", "C:\\Build Tool\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		
		Connection dbCon = DriverManager.getConnection("jdbc:mysql://" +host+ ":" +port+ "/qadb", "root", "Pramod@123");
		Statement s = dbCon.createStatement();
		ResultSet rs = s.executeQuery("select * from credentials where scenario = 'rewardscard'");
		
		while(rs.next()) 
		{
				
		user = rs.getString("username");
		pwd = rs.getString("password");
		
		}
		
		driver.get("https://login.salesforce.com/");
		driver.findElement(By.id("username")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.close();
		
		
	}

}
