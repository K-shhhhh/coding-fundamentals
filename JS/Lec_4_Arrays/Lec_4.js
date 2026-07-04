/*
Arrays
arrays are mutable while strings are not
Arrays internally in JS is an object only 
*/

// for loop
let superheroes = ["Batman","Superman","Spider-Man","Thor","Loki"];
let n = superheroes.length;
for(let i = 0;i<n;i++){
    console.log(superheroes[i]);
}

// for-of loop
let cousins = ["Hiyu", "Vero", "Kashu","Suhani","Adi"];
for(let ele of cousins){
    console.log(ele.toUpperCase());
}

/* 
Array-Methods : 
    1. push() : add to end
    2. pop() : delete from end
    3. toString() : converts array to string [new]
    4. concat() : joins multiple arrays & returns result 
    5. unshift() : add to start
    6. shift() : delete from start and return
    7. slice() : returns a piece of the array [startIdx, endIdx]
    8. splice() : change original array 
*/
let fooditems=["Apple", "Banana", "Chiku"];

fooditems.push("Chicken","Mutton"); // 1.

fooditems.pop(); // 2.

fooditems.unshift("Pork", "Beef"); // 5.

fooditems.shift(); // 6.

fooditems.splice(1,1,"Berry"); // 8.

for(let ele of fooditems){
    console.log(ele.toUpperCase());
}

console.log(fooditems.toString()); // 3.

let heroes = cousins.concat(superheroes); // 4.
console.log(heroes);


 
