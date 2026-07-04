/*
JS IS DYNAMIC, NOT LIKE C AND ALL THAT
to print something in console of the webpage we use console.log
to run a js file, html file is compulsory
*/
console.log("my name is krish");

/*
simply create variable and print on console
but this way is bad
*/
fullname = "tony stark"; // string
age = 24; // int
price = 99.99; // price
a = null; // special value
b = undefined; // special value (if you create a variable with no value, it will be undefined)
isFollow = true; // boolean
console.log(fullname);
console.log(age);
console.log(price);
console.log(a);
console.log(b);
console.log(isFollow);

/*
to declare variable is js, we use 3 keywords :-
    1. var (oldest) : variable can be redeclared and updated (global scope)
    2. let (new) : variable cannot be redeclared but can be updated (block scope)
    3. const (new) : variable cannot be redeclared or updated (block scope)
we mostly will use let and const
*/

let name; // can leave value using let 
name = "Leena Longwani"; // can update using let
console.log(name); 
const PI = 3.14; // cannot leave value and cannot update using const
console.log(PI);

// objects
// key-value pairs
// similar to dictionaries in python/C
// to access any key-value pair from object, we generally use (.) operator
// we can update a const object[key] but not a const variable 
const student = {
    FullName : "Hiyu Longwani",
    age:15,
    marks:0,
    isPass:false
};
student.age = student.age + 1; // update a key-value pair
console.log(student.FullName);
console.log(student.age);
console.log(student.marks);
console.log(student.isPass);