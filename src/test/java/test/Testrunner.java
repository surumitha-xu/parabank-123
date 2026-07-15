package test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import base.baseclass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(
		features="src\\test\\java\\feature2",
      glue="step",
      dryRun=false,
      monochrome=true,
      
      plugin = {
    		  "pretty",
    		  
    		  "html:target/CucumberReport.html",
    		   
    		  "json:target/Cucumber.json",
    		   
//    		  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    }
     )  

public class Testrunner extends baseclass{

	@BeforeClass
	 
	public static void Startup() {
		ChromebrowserLaunch();
		maximizeWindow();
		
	}
	 
   @AfterClass
  	public static void end() {
		quitchrome();
	}
}
