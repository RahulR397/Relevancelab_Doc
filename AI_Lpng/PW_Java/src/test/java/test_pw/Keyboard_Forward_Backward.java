package test_pw;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Keyboard_Forward_Backward {

	public static void main(String[] args) throws Exception {
		         Playwright playwright = Playwright.create();
		       Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		         Page page = browser.newPage();
		           page.navigate("https://freelance-learn-automation.vercel.app/login");
		            page.goBack();
		            Thread.sleep(2000);
		                
		            page.goForward();
		            Thread.sleep(2000);
		            
		            page.reload();
		            Thread.sleep(2000);
		            
		         Locator Sigin = page.locator("//*[text()='Sign in']");
		         System.out.println(Sigin.isVisible());
		         System.out.println(Sigin.isEnabled());
		         
		       Locator textSign = page.locator("//h2[@class='header']");
		        System.out.println(textSign.isVisible());
		        
		     Locator edit = page.locator("//input[@name='email1']");
		     System.out.println(edit.isEditable());
		     
		      Locator enab = page.locator("//input[@name='email1']");
		      System.out.println(enab.isEnabled());
		         
		      
		     
		            
		            page.close();
		                
		                

	}

}
