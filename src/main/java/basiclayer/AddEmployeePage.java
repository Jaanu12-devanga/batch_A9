package basiclayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {
	private By pim=By.xpath("//span[.='PIM']");
private By addemp=By.xpath("//a[.='Add Employee']");
private By firstname=By.name("firstName");
private By lastname=By.name("lastName");
private By save=By.xpath("//button[@type='submit']");
private WebDriver driver;

public AddEmployeePage(WebDriver driver)
{
	this.driver=driver;

}
public void clickAddEmp()
{
	driver.findElement(addemp).click();
}
public void enterFirstName(String text)
{
	driver.findElement(firstname).sendKeys(text);
}
public void enterLastName(String text)
{
	driver.findElement(lastname).sendKeys(text);
}
public void clickSave()
{
	driver.findElement(save).click();
}
}
