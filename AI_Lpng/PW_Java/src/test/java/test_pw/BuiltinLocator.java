package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BuiltinLocator {

	public static void main(String[] args) throws Exception {
		Playwright playwright = Playwright.create(); //Instance 
		
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 
		  Page page = browser.newPage();
		  
		  page.navigate("https://www.bankofamerica.com/");
		  
         page.locator("id=oid").fill("Rahul1234");
         Thread.sleep(1000);
         page.locator("id=pass").fill("Welcome1");
         Thread.sleep(1000);
         playwright.close();
	}

}
