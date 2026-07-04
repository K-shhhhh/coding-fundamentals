// Some more DOM Attributes:-

// 1. GetAttribute
let div = document.querySelector("div"); // access the element
console.log(div);

let id = div.getAttribute("id"); // gets the attribute [div]
console.log(id);

// 2. SetAttribute
let para = document.querySelector("p");
para.setAttribute("class","345"); // first arguement is the type of attribute and second is the name of new attribute

let newpara = para.getAttribute("class");
console.log(newpara);