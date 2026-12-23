package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PW_FindingElement {

	public static void main(String[] args) throws Exception {
Playwright playwright = Playwright.create();
		
		//Launching the Browser
		Browser  browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	
		System.out.println("Rahul");
		
		//Open a page 
		Page page = browser.newPage();
		
		//Navigate
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		Thread.sleep(5000);
		
		page.locator("id=email1").type("rr-consul@gmail.com", new Locator.TypeOptions().setDelay(200));
		Thread.sleep(2000);
		
		page.locator("id=password1").type("welcome1", new Locator.TypeOptions().setDelay(300));
		Thread.sleep(2000);
		
		page.locator("id=password1").clear();
		Thread.sleep(5000);
		
		
		page.locator("//button[text()='Sign in']").click();
		Thread.sleep(4000);
		
		page.close();
		browser.close();

	}

}
