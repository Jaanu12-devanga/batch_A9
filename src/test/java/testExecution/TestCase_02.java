package testExecution;

import org.testng.annotations.Test;

import Generic.Basepage;

public class TestCase_02 extends Basepage
{
@Test
public void addEmployee()
{
	db.clickpim();
	aep.clickAddEmp();
	aep.enterFirstName("aiden");
	aep.enterLastName("smith");
	aep.clickSave();
}
}
