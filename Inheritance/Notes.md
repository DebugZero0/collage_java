## Inheritance -> Inheritance is a mechanism in Java where one class acquires the properties (fields) and behaviors (methods) of another class

	The keyword 'extends' used to achieve it

##'Super' keyword 
	-> Used to invoke the constructor of parent class in the consructor of child class
	-> Used to seperate parent and child variable if same name is use to declare
	-> Used to call overriden parent method
	
##### No Static Context: Because super points to a specific object instance, it cannot be used inside static methods or static blocks. Attempting to do so results in a compile-time error.

#### Static bllock executes first when the class is loaded for execution .. 

A superclass reference variable can store a subclass object.
eg Parent x = new child();