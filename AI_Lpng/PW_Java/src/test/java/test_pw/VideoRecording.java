package test_pw;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VideoRecording {

	public static void main(String[] args) throws Exception {
		    Playwright playwright = Playwright.create();
		    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		     BrowserContext context = browser.newContext(new Browser.NewContextOptions().setRecordVideoDir(Paths.get("target/")));
		     //Launch the Context not browser so 
             Page page =  context.newPage();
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
             
              String videopath = page.video().path().toString();
              System.out.println("location is "+videopath);
              
             playwright.close();
                                       
	}

}
