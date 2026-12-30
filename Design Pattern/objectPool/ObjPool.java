package objectPool;

public class ObjPool {
	private static int count=0;
	private static int max_ins=5;
	
	private ObjPool(){
		System.out.println("Object created successfully..!");
	}
	
	public static ObjPool makeObj() {
		count++;
		if(count<=max_ins)
			return new ObjPool();
		return null;
	}
	
}

