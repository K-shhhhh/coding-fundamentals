/* 
Loops
just like in any other programming language, we use loops in JS
4 kinds of loops :-
    1. For Loop
    2. While Loop
    3. Do-While Loop
    4. For-Of Loop (new)
    5. For-In Loop (new)
*/

// 1. For Loop
for(let i = 1; i <=10;i++){
    console.log("Manchester United");
}

// 2. While Loop
let i = 1;
while (i <= 9){
    console.log("Manchester United");
    i++;
}

// 3. Do while Loop
let j = 1;
do{
    console.log("Manchester United");
    j++;
} while(j <= 8);

// 4. For-Of Loop : help us use loops on strings and arrays
let str = "Manchester United";
for (let i of str){
    console.log(i);
}

// 5. For-In Loop : help us iterate on objects and arrays
let student = {
    name : "Manchester United",
    age:100,
    Trophies:20,
    isLegendary:true,
};

for(let key in student){ // it will print the key-value pairs
    console.log("key = " , key , "value = " , student[key]);
}

/*
template literals / String interpolation
when we want to print an objects key-value pair, its better to use literals
you can do arithmatic in it as well
*/

let obj = {
    item:"pen",
    price:10,
};
let output = `the cost of ${obj.item} is ${obj.price}`; // use backtick, $ and {}
console.log(output);
