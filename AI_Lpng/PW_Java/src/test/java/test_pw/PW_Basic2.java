package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PW_Basic2 {

	public static void main(String[] args) throws Exception {
		// Creating instance
		Playwright playwright = Playwright.create();
		
		//Launching the Browser
		Browser  browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	
		System.out.println("Rahul");
		
		//Open a page 
		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		Thread.sleep(5000);
		
		//Title
	  String appTitle = page.title();
	  
	  //Current url 
	     String appurl= page.url();
	     
	     System.out.println("Apptitle is: "+appTitle);
	     System.out.println("Appurl is: "+appurl);
	  
		page.close(); browser.close(); playwright.close();
		 
		
	}
}
