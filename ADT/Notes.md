#ADT - Abstract Data Type -> Data + operations

A conceptual model that defines a data type solely by the behavior of its operations and the data it holds, completely hiding the underlying implementation details

	eg. List ,Stack , Queue , Map

## Generics =>  <wrapperclass>
It gives you type safety at compile time.
It specifies what type of data is to be taken
Why wrapper class ? For primitive type of data Wrapper class is used

### without it 
	Stack st = new Stack();
	st.push(10);
	st.push("Hello");
	st.push(3.14); // All allowed
	
