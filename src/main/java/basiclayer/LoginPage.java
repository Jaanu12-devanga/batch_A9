package basiclayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private By usn=By.name("username");
	private By psw=By.name("password");
	private By loginBtn=By.xpath("//button[.=' Login ']");
	private WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void enterUsername(String text)
	{
		driver.findElement(usn).sendKeys(text);
	}
	public void enterPassword(String text)
	{
		driver.findElement(psw).sendKeys(text);
	}
		public void clickLogin()
		{
			driver.findElement(loginBtn).click();
		}
	}

