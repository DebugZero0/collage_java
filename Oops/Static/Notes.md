# Static means 
-> Belongs to the class
-> static variables are allocated memory only once
-> static block used for initializing static data when the class is first loaded
-> static method cannot directly access static members

## Static method   -> No need to create an obj to access its properties and behaviours
## Static varibale -> Data of that varible is shared will all the objects of that class

Non-static/Instance variable -> Each object has there own copy ie. no sharing of data of that variable

When you write ClassName.methodName(), the JVM does not look at the Heap memory (where objects live). Instead, it looks directly at the Method Area (specifically, the Metaspace), where the class definition itself is stored.

	If Main method is in same class then no need of className.methodName(). 
	You can directly call the method -> methodName();
	