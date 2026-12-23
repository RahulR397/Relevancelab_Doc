import  { test, expect } from "@playwright/test";

test("Login page of Freelancer Autom", async({page}) =>{
    page.goto("https://freelance-learn-automation.vercel.app/login");
     console.log (page.url());
     console.log(page.title());

  // await page.locator("//input[@name='email1']").fill("admin");
    await page.getByPlaceholder('Enter Email').fill("admin@email.com");
    await page.locator('#password1:visible').fill("admin@123");
  //  await page.getByRole('button', { name: 'Sign in' }).click();
  //  await expect(page).toHaveTitle(/Automation/);
   await page.getByRole('link', { name: 'New user? Signup' }).click
  await expect(console.log(page.title()));
   await page.getByRole('textbox', { name: 'Name' }).fill("Rahul");
   await page.getByRole('textbox', { name: 'Email' }).fill("tovinotmoas@gmail.com");
   await page.getByPlaceholder('Password').fill("Welcome1@12345");
   await page.getByRole('checkbox', { name: 'SQL1' }).click();
   await page.getByRole('checkbox', { name: 'testing' }).click();
   await page.locator('#gender2').click();
   await page.locator("//select[@name='state']").selectOption("Kerala");
   await page.locator("//select[@id='hobbies']").selectOption("Singing");
   await page.locator("//button[@type='submit']").click();




})