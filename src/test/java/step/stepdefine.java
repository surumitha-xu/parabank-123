package step;

import java.io.IOException;

import org.junit.Assert;

import base.baseclass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.pomclass;

public class stepdefine extends baseclass {
	pomclass pom1 = new pomclass(driver);
	@Given("user is on the parabank loginpage")
	public void user_is_on_the_parabank_loginpage() throws IOException {
		enterApplicationUrl("https://parabank.parasoft.com/parabank/index.htm");
		capturescreenshot("loginpage");
	}

	@When("user login with valid credendial  and send amound to transaction")
	public void user_login_with_valid_credendial_and_send_amound_to_transaction() {
		waitForvisibility(pom1.sendusername());
		insertvalue(pom1.sendusername(),"priyatharshini");
		waitForvisibility(pom1.sendpassword());
		insertvalue(pom1.sendpassword(),"priya@1234");
		waitForvisibility(pom1.clicklogin());
		clickElement(pom1.clicklogin());
		waitForvisibility(pom1.clickfundtransfer());
		clickElement(pom1.clickfundtransfer());
		waitForvisibility(pom1.sendamount());
		insertvalue(pom1.sendamount(),"5000");
		clickElement(pom1.clicktransferbutton());
	}

	@Then("verifying the amount transfer successfully.")
	public void verifying_the_amount_transfer_successfully() {
		waitForvisibility(pom1.getsuccessmessage());
		Assert.assertTrue(pom1.getsuccessmessage().getText().contains("Transfer"));
	}




}
