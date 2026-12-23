package test_pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

public class Dropdown {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		 Playwright playwright = Playwright.create();
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		     Page page =  browser.newPage();
		     page.navigate("https://testautomationpractice.blogspot.com/");
		      /*page.locator("id=country").selectOption("australia");*/
		     page.selectOption("id=country", "australia");
		     Thread.sleep(1000);
		     page.selectOption("id=colors","green");
		     Thread.sleep(1000);
		     page.selectOption("id=animals", "cheetah");
		     Thread.sleep(1000);
		     page.locator("id=datepicker").click();
		     Locator dateInput = page.locator("#datepicker");
		     dateInput.click();

		     Locator calendar = page.locator("#ui-datepicker-div");
		     calendar.waitFor();

		     // Today's cell is marked ui-datepicker-today; no month/year change needed
		     calendar.locator("td.ui-datepicker-today > a").click();

		     
		     
		         
	}

}
