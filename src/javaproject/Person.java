package javaproject;

import java.io.Serializable;

public class Person implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String name;
	private final long national_id;
	
	public Person(String name,long national_id) {
		
        this.name=name;
        this.national_id=national_id;
        
        
	}
	public String getName() {
		return this.name;
		
	}
	public String  toString() {
		String a = "Isim: "+this.name+"  Kimlik  numarasi:  "+this.national_id;
		return a;
		
				
		
	}
	
	public long getID() {
		// TODO Auto-generated method stub
		return national_id;
	}
	
	
	

}
