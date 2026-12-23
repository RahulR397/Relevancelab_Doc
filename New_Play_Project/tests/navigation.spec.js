import test from "@playwright/test";


test("Navigation Pratice", async({page})=> {
   page.goto("https://testautomationpractice.blogspot.com/");

    await page.goBack();
    page.setDefaultTimeout(14000);

    await page.goForward();

    await page.reload();


})

