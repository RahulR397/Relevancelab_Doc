const {test, expect} = require('@playwright/test');

test.only('First Playwright test', async ({ browser }) => {
//test case ,title             ananmons funciton
    const context = await browser.newContext();
    const page = await context.newPage();

    await page.goto("https://uat-slz.scholasticlearningzone.com/resources/dp-int/dist/#/login3/INDWRHY");
    console.log(await page.title());
  await page.locator('#username').fill("schooladmin");
  await page.locator("[id='password']").fill("welcome122");
  await page.locator("//button[normalize-space()='LOGIN']").click();
  console.log(await page.locator("//div[@role='alert']").textContent());
  

 
        

});


test('Page Playwright test', async ({page})=>
{
   //chrome - plugins/ cookies
       
       await  page.goto("https://google.com");
       console.log(await page.title());
    await  expect(page).toHaveTitle("Google");

});