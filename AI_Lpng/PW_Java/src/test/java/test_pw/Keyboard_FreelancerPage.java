package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Keyboard_FreelancerPage {

	public static void main(String[] args) throws Exception {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
          Page page = browser.newPage();
          
          page.navigate("https://freelance-learn-automation.vercel.app/login");
          Thread.sleep(2000);
          
          page.locator("//input[@type='email']").fill("rrahulnair@gmajd.cm");
          page.keyboard().press("Control+A");
          page.keyboard().press("Control+C");
          page.keyboard().press("Tab");
          page.keyboard().press("Control+V");
          Thread.sleep(2000);
          page.locator("//button[@type='submit']").click();
          Thread.sleep(2000);
          
          playwright.close();
          
                       
	}

}
