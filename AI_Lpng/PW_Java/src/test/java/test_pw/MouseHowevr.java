package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class MouseHowevr {

	public static void main(String[] args) throws Exception {
		Playwright playwright= Playwright.create();
	    Browser browser  = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	    Page page = browser.newPage();
	     page.navigate("https://www.naukri.com/");
	    Locator jobmenu = page.locator("//*[text()='Jobs']");
	    jobmenu.hover();
	    Thread.sleep(3000);
	    
	    page.locator("//*[text()='Jobs in Bangalore']").click();
	    Thread.sleep(3000);
	    System.out.println(page.title());
	    Locator checkbox = page.locator("//input[@id='chk-0-3 Lakhs-ctcFilter-']");
	                       page.locator("//i[@class='ni-icon-unchecked']").check();

	    	System.out.println("Checkbox selected: " + checkbox.isChecked());
	}

}
