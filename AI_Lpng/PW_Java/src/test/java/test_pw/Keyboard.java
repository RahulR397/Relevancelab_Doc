package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Keyboard {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
      Playwright playwright= Playwright.create();
     Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
      Page page = browser.newPage();
       page.navigate("https://www.toptal.com/developers/keycode");
       Thread.sleep(1000);
       page.keyboard().press("S");
       Thread.sleep(1000);
       
       page.keyboard().press("D");
       Thread.sleep(1000);
       
		/*
		 * page.keyboard().press("CONTROL+A"); Thread.sleep(1000);
		 */
       
       page.keyboard().press("Enter");
       Thread.sleep(1000);
       
       page.keyboard().press("Backspace");
       Thread.sleep(1000);
       
       page.keyboard().press("Shift");
       Thread.sleep(1000);
       
		/*
		 * page.keyboard().press("CONTROL+A"); Thread.sleep(1000);
		 */
       
       page.keyboard().press("Tab");
       Thread.sleep(1000);
        
       playwright.close();
 
	}

}
