package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class GetAttributeTextontent {

	public static void main(String[] args) throws Exception {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");

		Locator Sigin = page.locator("//input[@name='password1']");

		String Placeholdervalue = Sigin.getAttribute("placeholder");
		System.out.println(Placeholdervalue);

		String Phol = page.locator("//input[@name='password1']").getAttribute("placeholder");
		System.out.println(Phol);

		String textofcon = page.locator("//button[@class='submit-btn']").textContent();
		System.out.println(textofcon);

		
		  Locator link = page.locator("a"); 
		  Thread.sleep(2000);
		  System.out.println(link.count());
		 
		 
	//	Locator link1 = page.locator("img"); 
	//	System.out.println(link1.count());
		
		 
		 for(int i=0; i<link.count();i++) {
		 System.out.println(link.nth(i).textContent());
		 }
		 page.close();
		
	}

}
