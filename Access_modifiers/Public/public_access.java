package Public;

import Example.Data;

public class public_access {

	public static void main(String[] args) {
		Data dt=new Data();
		System.out.println(dt.a); 
	}

}
// Accessable from diff package , class