The Iterator Design Pattern is a behavioral pattern that separates the traversal logic from the collection. It allows clients to access collection elements sequentially using the Iterator interface (hasNext() and next()) without exposing the collection's internal structure, making code more flexible and reusable.

### Use the Iterator pattern when:
	> You need to traverse elements of a collection one by one.
	> You want to hide the internal implementation of the collection.
	> The same traversal logic should work for different collections (ArrayList, HashSet, LinkedList, etc.).
	> You want safe removal of elements during iteration using
	
## Advantages
	Hides internal data structure.
	Easy traversal of collections.
	Works with different collection types.
	Cleaner and reusable code.
	
## Disadvantages
	Slightly increases the number of objects.
	Only sequential traversal (unless a specialized iterator is used).