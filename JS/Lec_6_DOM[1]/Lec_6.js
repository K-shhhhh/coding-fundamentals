/*
DOM : Document Object Model
Window object is made by browser automaticlly
all data from html can be accessed by JS
when the html data is accessed via JS, it is converted into an object called Document
this Document is stored in Window as a model and is called DOM
The diagram :- [each level is called node]

                        Window
                          |
                          |
                        Document
                          |
                          |
                         HTML
                    ______|______
                   |             |
                   |             |
                 Head           Body
              ____|____      ____|____
             |         |    |         |
            Title    Link  Div      Script
                        
*/

// html code in js can be accessed with 
console.dir(document.body.innerHTML); // the code
console.log(document.body); // the whole tree

// the use of this is when we want to change html during runtime [dynamically]
// we can make changes through js only in here or in console

document.body.style.background = "Red"; // changing background to red
document.body.childNodes[1].textContent = "ABCD"; // changing the heading 

// accessing html elements
let heading = document.getElementById("heading"); // using heading
console.log(heading);
let notheading = document.getElementsByClassName("notheading"); // using class
console.log(notheading);
let para = document.getElementsByTagName("p"); // using tagname
console.log(para);
console.log("\n");

// but the best one to access is query selector as we can pass ID, CLASS OR TAG any in it
let PARA = document.querySelector("p"); // the first para
console.log(PARA);
let HEADING = document.querySelector("#heading"); // the first heading
console.log(HEADING);
let NOTHEADING = document.querySelector(".notheading"); // the first button
console.log(NOTHEADING);
let PARA_ALL = document.querySelectorAll("p"); // nodelist of all para
console.log(PARA_ALL);
