package basiclayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage {

private By dashboard=By.xpath("//h6[.='Dashboard']");
private By profileOptions=By.xpath("//span[@class='oxd-userdropdown-tab']");
private By pim=By.xpath("//span[.='PIM']");
private By logout=By.xpath("//a[.='Logout']");
private WebDriver driver;
 
public DashboardPage(WebDriver driver)
{
	this.driver=driver;
}
public WebElement getDashboard()
{
	WebElement dashboardElement=driver.findElement(dashboard);
	return dashboardElement;
}
public void clickOption()
{
	driver.findElement(profileOptions).click();
}
public void clickLogout()
{
	driver.findElement(logout).click();
}
public void clickpim() {
driver.findElement(pim).click();	
}
}

