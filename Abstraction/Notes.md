Abstarction is the process of hinding the implemantation details from the user, only the functionality will be provided to the user

It is acheived by using abstact classes and interfaces

# ABSTRACT CLASS....
- Creating Object of an abstract class is not possible
- An abstract method is written in abstract class only
- An Abs class may or may not have abstarct method
- To use an abstarct class you have to inherit it from another class, provided implemenatation to the abstract method present in it ... done by the Keyword 'extends'
- Instance variable , concrete method , Abs method all are allowed in an abs class


# INTERFACES....
- Only abstract methods are allowed and
- Fields declared with static final are also allowed.
- The abs class is inherited by child with 'implements' keyword ,provided the abs method is overriden and present in it.
- Multiple interface inheritance are possible

##	After java 8 Methods with default and static access modifiers are also allowed in Interface

-A class can never extends an Interface it always implements
-An Interface can extends or implement another Interface