ObjPool Design Pattern ensures that only one instance of a class is created throughout the entire application and provides global point of access to that instance

### Key Features
	1.Only one object of the class can exist
	2.The instance is shared acress the program
	3.Constructor is mde private to prevent direct object creation
	4.A static method is used to return the single instance