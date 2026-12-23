package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class CheckBoxOperation {

	public static void main(String[] args) throws Exception {
		Playwright playwright = Playwright.create(); //Instance 
		
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 
		  Page page = browser.newPage();
		  
		  page.navigate("https://www.bankofamerica.com/");
		  
		   Locator checkbox = page.locator("//input[@id='saveOnlineID']");
		   
		  PlaywrightAssertions.assertThat(checkbox).not().isChecked();
		  checkbox.check();
		  Thread.sleep(2000);
		  
		  PlaywrightAssertions.assertThat(checkbox).isChecked();
		  
		  checkbox.uncheck();
		  Thread.sleep(2000);
		  PlaywrightAssertions.assertThat(checkbox).not().isChecked();
		  
			/*
			 * page.close(); browser.close();
			 */
		  playwright.close();
		               
		

	}

}
