package javaproject;

import java.io.Serializable;
import java.util.LinkedList;

public class Section implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private final int id;
	private String name;
	private LinkedList<Doctor> doctors;
	public Section(int id, String name) {
		this.id = id;
		this.name = name;
		this.doctors= new LinkedList<>();
		
	}
	public Doctor getDoctor(int diploma_id) {
		Doctor var= null;
		
		for (Doctor doctor : doctors) {
			if(doctor.getDiplomaID()==diploma_id) {
			    var= doctor;
				return var;
			}
		}
		return var;
		
		
		
	}
	public void addDoctor(Doctor doctor) {
		
		if(getDoctor(doctor.getDiplomaID())==null) {
			this.doctors.add(doctor);
			
		}
		else {
			System.out.println("Eklemek istenen doktor zaten listede var");
			
		}
		
	}
	public int getId() {
		return id;
	}
	public LinkedList<Doctor> getDoctors() {
		return doctors;
	}
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
