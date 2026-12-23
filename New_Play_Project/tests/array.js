let arr=[10,20,30];

let copyarr=[...arr];

console.log(copyarr);

let arr1=[10,20,30];
let arr2=[40,50,60];
let arr3=[...arr1,...arr2];
console.log(arr3)

let rest=[5,6,...arr1];
console.log(rest)

let rest1=[...arr1,50,60,70,...arr2];
console.log(rest1)