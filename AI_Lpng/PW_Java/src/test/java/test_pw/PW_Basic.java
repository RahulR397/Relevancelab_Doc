package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PW_Basic {

	public static void main(String[] args) {
		// Creating instance
		Playwright playwright = Playwright.create();
		
		//Launching the Browser
		Browser  browser = playwright.chromium().launch();
		
		System.out.println("Rahul");
		
		//Open a page 
		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		page.close();
		browser.close();
		playwright.close();
		
		
	}

}
