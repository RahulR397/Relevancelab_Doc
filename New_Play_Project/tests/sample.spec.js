import test from "@playwright/test";



test("Sample test-scenario-1", async function({page}) {
 
    console.log("Sample test-scenario-1");

    console.log("Sample test-scenarion 1 is running ");

    console.log("Sample test-sceanrio 1 is finished");

   await page.goto("https://www.facebook.com/");
}) 

test("Sample test-scenario-2", async ({page}) => {
 
    console.log("Sample test-scenario-2");

    console.log("Sample test-scenarion 2 is running ");

    console.log("Sample test-sceanrio 2 is finished");

   await page.goto("https://www.facebook.com/");
}) 

