import { resolve } from "node:dns";

console.log("Started");

function delay(){
    return new Promise((resolve) => {
            setTimeout(() => {
                console.log("Helooo");
                resolve();
            }, 6000);
    });
}

