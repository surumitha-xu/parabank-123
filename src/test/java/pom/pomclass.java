package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pomclass {
	 WebDriver driver;
	    public pomclass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	    
//	    ==============locator=======================
	    @FindBy(name="username")
	    private WebElement username;
	    
	    @FindBy(name="password")
	    private WebElement password;
	    
	    @FindBy(xpath="//input[@type='submit']")
	    private WebElement login;
	    
	    @FindBy(xpath="//a[contains(text(),'Transfer Funds')]")
	    private WebElement fundtransfer;
	    
	    @FindBy(id="amount")
	    private WebElement amount;
	    
	    @FindBy(xpath="//input[@type='submit']")
	    private WebElement transferbutton;
	    
	    @FindBy(xpath="(//h1[@class='title'])[2]")
	    private WebElement successmessage;
	    
	    
	    

	    
	    
	    
	    
	    
//	    ==================getters========================
	    public WebElement sendusername() {
	    	return username;
	    }
	    public WebElement sendpassword() {
	    	return password;
	    }
	    public WebElement clicklogin() {
	    	return login;
	    }
	    public WebElement clickfundtransfer() {
	    	return fundtransfer;
	    }
	    public WebElement sendamount() {
	    	return amount;
	    }
	    public WebElement clicktransferbutton() {
	    	return transferbutton;
	    }
	    public WebElement getsuccessmessage() {
	    	return successmessage;
	    }
}



