package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Codgen {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create(); //Instance 
		
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 
		  Page page = browser.newPage();
		  
		  page.navigate("https://www.facebook.com/");
		  
		  page.pause();
	}

}
