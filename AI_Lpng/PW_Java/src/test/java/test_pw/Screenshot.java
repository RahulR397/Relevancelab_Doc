package test_pw;

import java.nio.file.Path;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Screenshot {

	public static void main(String[] args) throws Exception {
		Playwright playwright = Playwright.create();
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		     Page page =  browser.newPage();
		     page.navigate("https://www.olaelectric.com/");
		     Thread.sleep(2000);
		     String P = "C:\\Users\\RLE0737\\Desktop\\Test\\ola.png";
		     page.screenshot(new Page.ScreenshotOptions().setPath(Path.of(P)).setFullPage(true));
		     	

	}

}
