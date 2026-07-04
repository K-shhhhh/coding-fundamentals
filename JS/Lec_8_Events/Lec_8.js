/*
EVENTS : CHANGE IN THE STATE OF OBJECT
there are so many different events we can have like :-
    1. click [single click double click]
    2. hover 
    3. keys [press any key or something]

syntax for doing in JS is to make an arrow function: 
node.event = () => {
    some work
    }
*/
let btn1 = document.querySelector("#btn1");
btn1.onclick = () =>{
    console.log("btn1 was clicked");
    let a = 0;
    a++;
    console.log(a);
}

let div = document.querySelector("div");;
div.onmouseover = () => {
    console.log("you are inside div");
    let a = 0;
    a++;
    console.log(a);
}
/*
Event Listener : a function waits and listens the event and then does work
syntax :-
    node.addEventListener(event,callback); [callback is also a function]
    
To remove, we would first need to create a variable and store the arraw function in it      
Syntax :-  
    let const abc = node.addEventListener(event,callback);
    node.removeEventListener(event,abc);
*/
let btn2 = document.querySelector("#btn2");
btn2.addEventListener("click", () =>{
    console.log("btn2 was clicked");
    let a = 0;
    a++;
    console.log(a);
});

