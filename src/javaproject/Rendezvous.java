package javaproject;

import java.io.Serializable;
import java.util.Date;

public class Rendezvous implements Serializable{

	static final long serialVersionUID = 1L;
	private Date datetime;
	private Doctor doctor;
	private Patient patient;
	public Doctor getDoctor() {
		return doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	
	public Rendezvous(Date datetime, Doctor doctor, Patient patient) {
		this.datetime = datetime;
		this.doctor = doctor;
		this.patient = patient;
	}

	public Date getDatetime() {
		return datetime;
	}

	
	
	
	
	

}
