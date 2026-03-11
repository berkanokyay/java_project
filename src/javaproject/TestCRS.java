package javaproject;

import javaproject.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestCRS {

	 @Test
	    public void testPersonInitialization() {
	        Person person = new Person("Dr. Mustafa Kutlu", 123456789L);
	        assertEquals("Dr. Mustafa Kutlu", person.getName());
	        assertEquals(123456789L, person.getID());
	        assertTrue(person.toString().contains("Mustafa Kutlu"));
	        assertTrue(person.toString().contains("123456789"));
	    }

	    @Test
	    public void testDoctorInitialization() {
	        Doctor doctor = new Doctor("Dr. Kaya Aslan", 987654321L);
	        assertEquals("Dr. Kaya Aslan", doctor.getName());
	        assertNotNull(doctor.getDiplomaID());
	    }

	    @Test
	    public void testaddDoctor() {
	        Section section = new Section(1, "Kardiyoloji");
	        Doctor doctor = new Doctor("Dr. İrem Aslan", 111222333);
	       
	        
	        section.addDoctor(doctor);
	      

	        Doctor retrievedDoctor = section.getDoctor(doctor.getDiplomaID());
	        
	        assertNotNull(retrievedDoctor);
	        assertEquals("Dr. İrem Aslan", retrievedDoctor.getName());
	        assertEquals(111222333L, retrievedDoctor.getID());

	        Doctor duplicateDoctor = doctor;
	        section.addDoctor(duplicateDoctor);
	        assertEquals(1, section.getDoctors().size());
	    }

	    @Test
	    public void testaddRendezvous() {
	        Doctor doctor = new Doctor("Dr. Esma Tas", 123123123);
	        Schedule schedule = new Schedule();
	        schedule.setDoctor(doctor);
	        Patient patient = new Patient("ali", 999888777);

	        Date futureDate = new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000);

	        boolean result = schedule.addRendezvous(patient, futureDate);
	        assertTrue(result);

	        LinkedList<Rendezvous> sessions = schedule.getSessions();
	        assertEquals(1, sessions.size());
	        assertEquals("ali", sessions.get(0).getPatient().getName());
	        assertEquals("Dr. Esma Tas", sessions.get(0).getDoctor().getName());
	    }

	    @Test
	    public void testaddSection() {
	        Hospital hospital = new Hospital(101, "Istanbul Hastanesi");
	        Section section = new Section(2, "Noroloji");

	        hospital.addSection(section);
	        assertNotNull(hospital.getSection(2));
	        assertEquals("Noroloji", hospital.getSection(2).getName());

	       

	       
	        Section retrievedSection = hospital.getSections().get(0);
	        assertEquals(section.getId(), retrievedSection.getId());
	        assertEquals(section.getName(), retrievedSection.getName());
	    }

	    @Test
	    public void testmakeRendezvous() {
	        CRS crs = new CRS();

	        
	        Patient patient = new Patient("berkan", 121212121L);
	        crs.getPatients().put(patient.getID(), patient);

	        
	        Hospital hospital = new Hospital(201, "Anadolu Hastanesi");
	        Section section = new Section(301, "Ortopedi");
	        Doctor doctor = new Doctor("Dr. Fevzi Cakir", 313131313L);

	        hospital.addSection(section);
	        section.addDoctor(doctor);

	        crs.getHospitals().put(hospital.getId(), hospital);

	        
	        Date desiredDate = new Date(System.currentTimeMillis() + 48 * 60 * 60 * 1000);
	        boolean success = false;
	        try {
	            success = crs.makeRendezvous(patient.getID(), hospital.getId(), section.getId(), doctor.getDiplomaID(), desiredDate);
	        }
	        
	        
	        catch (Exception e) {
	        	System.out.println("haaa");
	        }

	        assertTrue(success);
	        assertEquals(1, crs.getRendezvous().size());
	        Rendezvous rendezvous = crs.getRendezvous().get(0);
	        assertEquals("berkan", rendezvous.getPatient().getName());
	        assertEquals("Dr. Fevzi Cakir", rendezvous.getDoctor().getName());
	    }
}


