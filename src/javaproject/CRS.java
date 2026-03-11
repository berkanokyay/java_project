package javaproject;

import java.io.*;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;

public class CRS {

	private HashMap<Long,Patient> patients;
	private LinkedList<Rendezvous> rendezvous;
	private HashMap<Integer,Hospital> hospitals;
	
	
	


	public CRS() {
		this.hospitals= new HashMap<>();
		this.patients=new HashMap<>();
		this.rendezvous= new LinkedList<>();
		
	}
	public boolean makeRendezvous(long patientID, int hospitalID, int sectionID, int diplomaID, Date desiredDate) {
	    Patient patient = patients.get(patientID);
	    Hospital hospital = hospitals.get(hospitalID);
	    Section section = hospital.getSection(sectionID);
	    Doctor doctor = section.getDoctor(diplomaID);
	    Schedule schedule = doctor.getSchedule();
	    

	    boolean success = schedule.addRendezvous(patient, desiredDate);
	    

	    if (success) {
	        Rendezvous rendezvous = new Rendezvous(desiredDate, doctor, patient);
	        
	        this.rendezvous.add(rendezvous);
	        System.out.println("Randevu basariyla eklendi: Tarih = " + desiredDate +
	                           ", Hasta = " + patient.getName() +
	                           ", Doktor = " + doctor.getName());
	    } else {
	        System.out.println("Randevu eklenemedi: Tarih uygun degil veya kontenjan dolmus.");
	    }

	    return success;
	}





	
	public void loadTablesToDisk(String fullPath) throws IOException, ClassNotFoundException {
	    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fullPath))) {
	        @SuppressWarnings("unchecked")
	        HashMap<Long, Patient> loadedPatients = (HashMap<Long, Patient>) ois.readObject();
	        @SuppressWarnings("unchecked")
	        LinkedList<Rendezvous> loadedRendezvous = (LinkedList<Rendezvous>) ois.readObject();
	        @SuppressWarnings("unchecked")
	        HashMap<Integer, Hospital> loadedHospitals = (HashMap<Integer, Hospital>) ois.readObject();

	        this.patients = loadedPatients;
	        this.rendezvous = loadedRendezvous;this.hospitals = loadedHospitals;

	        System.out.println("Yukleme basariyla tamamlandi.");
	    }
	    catch (IOException e) {
	        System.out.println("Hata:: Dosya okunurken  bir sorun olustu.");
	        e.printStackTrace();
	    } 
	    
	    catch (ClassNotFoundException e) {
	        System.out.println("Hata: Beklenmeyen bir sinif hatasi olustu.");
	        e.printStackTrace();
	        
	    }
	}

	 public void saveTablesToDisk(String fullPath) throws IOException {
	        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fullPath))) {
	            out.writeObject(patients);
	            out.writeObject(rendezvous);
	            out.writeObject(hospitals);
	            out.close();
	            
	            System.out.println("Yukleme  basariyla tamamlandi" );
	        }
	        catch(IOException e) {
	        	System.out.println("hata oldu!!!!");
	        	e.printStackTrace();
	        }
}
	 public HashMap<Long, Patient> getPatients() {
			return patients;
		}


		public LinkedList<Rendezvous> getRendezvous() {
			return this.rendezvous;
		}


		public HashMap<Integer, Hospital> getHospitals() {
			return hospitals;
		}

}
