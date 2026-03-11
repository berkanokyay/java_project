package javaproject;

import java.util.Random;

public class Doctor extends Person {
	

	private static final long serialVersionUID = 1L;
	private final int diploma_id;
	private Schedule schedule;
	

	public Doctor(String name, long national_id) {
		super(name, national_id);
		Random random= new Random();
		int var=random.nextInt(1000, 9999);
		this.diploma_id= var;
		this.schedule= new Schedule();
		
		
		
	}
	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}
	public Schedule getSchedule() {
		return this.schedule;
		
	}
	public String toString() {
		String a= super.toString()+"diploma numarasi "+this.diploma_id;
		return a;
		
	}
	public long getID() {
		return super.getID();
	}
	public Integer getDiplomaID() {
		return diploma_id;
		// TODO Auto-generated method stub
	}

	

}
