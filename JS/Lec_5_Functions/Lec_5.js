/*    
functions basically take input, perform work and give output
but when these functions are associated with an object/data structure, then it is called a method

BASIC FUNCTIONS :-
    
    1. Function defination :-
        function functionname(param1,param2....){
            some work
        }
        
    2. Function Call/ Invoke :-
        functionname();
*/

function sum(a, b){ // while defining we say parameter
    console.log(a+b);
}

sum(5,5); // while calling we say arguements

function multi(a,b){ // these are local variables
    m = a*b;
    return m // we can return a function as well, after this no code will be executed
}

multi(3,4); // this wont print anything
console.log(multi(3,4)); // this will print

/* 
Arrow Functions 

    Function defination:-
        (param1,param2...) => {
            some work
        }

we can store the function in a variable and then print
*/

const arrowSum = (a,b) =>{
    console.log(a+b);
}

console.log(arrowSum); // will print the whole arrowfunction
arrowSum(5,50); // will print the actual code inside

/*
forEach Loop in arrays
Its a method associated with arrays
basically its a loop that goes to every index in the array
we dont even need to print this, it will print automatically
in JS, you can take a function as a parameter in another function 
functions that take functions as parameter or return them are called higher order functions
functions that are used in higher order functions/methods are called callback functions


Function Defination :- [generally we use arrow function in this]
    arr.forEach((val, index, array) => {
        console.log(val, index, array);
})
*/

let arr = ["delhi","mumbai","surat"];

arr.forEach((val, index, array) => { // will go through each element in array
    console.log(val.toUpperCase(), index, array);
})

let array = [2,4,6,8];
array.forEach((val, index)=>{
    console.log(`Number : ${val}, Square : ${(val*val)}, Index : ${index}`);
})






