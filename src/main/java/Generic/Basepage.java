package Generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import basiclayer.AddEmployeePage;
import basiclayer.DashboardPage;
import basiclayer.LoginPage;

public class Basepage
{
public WebDriver driver;
public DashboardPage db;
public LoginPage lp;
public AddEmployeePage aep;

@BeforeMethod
public void setUp()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 lp=new LoginPage(driver);
 db=new DashboardPage(driver);
 aep=new AddEmployeePage(driver);
lp.enterUsername("Admin");
lp.enterPassword("admin123");
lp.clickLogin();
}
@AfterMethod
public void tearDown()
{
	db.clickOption();
	db.clickLogout();
	driver.quit();
}
}
