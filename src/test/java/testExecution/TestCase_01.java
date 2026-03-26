package testExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import Generic.Basepage;

public class TestCase_01 extends Basepage {
@Test
public void verifyDashboard()
{
	String Expected_Result="Dashboard";
	String actual_result=db.getDashboard().getText();
	Assert.assertEquals(actual_result, Expected_Result);
	System.out.println("Dashboard verified");

	}
}
