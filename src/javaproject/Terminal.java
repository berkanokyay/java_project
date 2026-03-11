package javaproject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class Terminal {
	

	 public static CRS initializeSampleData() {
	        CRS clinic = new CRS();

	        Hospital istanbulHospital = new Hospital(1001, "Istanbul Hastanesi");

	        Section eyeSection = new Section(101, "Goz Hastaliklari");
	        Section internalMedicineSection = new Section(102, "Dahiliye");
	        Section cardiologySection = new Section(103, "Kardiyoloji");
	        Section dermatologySection = new Section(104, "Dermatoloji");
	        Section entSection = new Section(105, "KBB");

	        eyeSection.addDoctor(new Doctor("Dr. Ahmet Aslan (Istanbul)", 22011001));
	        eyeSection.addDoctor(new Doctor("Dr. Zeynep Yilmaz (Istanbul)", 22011002));
	        internalMedicineSection.addDoctor(new Doctor("Dr. Mehmet Demir (Istanbul)", 22011003));
	        internalMedicineSection.addDoctor(new Doctor("Dr. Selin Kaya (Istanbul)", 22011004));
	        cardiologySection.addDoctor(new Doctor("Dr. Cem Karadag (Istanbul)", 22011005));
	        cardiologySection.addDoctor(new Doctor("Dr. Ayse Karaca (Istanbul)", 22011006));
	        dermatologySection.addDoctor(new Doctor("Dr. Ebru Balci (Istanbul)", 22011007));
	        dermatologySection.addDoctor(new Doctor("Dr. Okan Yavuz (Istanbul)", 22011008));
	        entSection.addDoctor(new Doctor("Dr. Kerem Kilic (Istanbul)", 22011009));
	        entSection.addDoctor(new Doctor("Dr. Deniz Aksoy (Istanbul)", 22011010));

	        istanbulHospital.addSection(eyeSection);
	        istanbulHospital.addSection(internalMedicineSection);
	        istanbulHospital.addSection(cardiologySection);
	        istanbulHospital.addSection(dermatologySection);
	        istanbulHospital.addSection(entSection);

	        Hospital marmaraHospital = new Hospital(1002, "Marmara Hastanesi");

	        Section marmaraEyeSection = new Section(201, "Goz Hastaliklari");
	        Section marmaraCardiologySection = new Section(202, "Kardiyoloji");
	        Section marmaraDermatologySection = new Section(203, "Dermatoloji");

	        marmaraEyeSection.addDoctor(new Doctor("Dr. Fatma Gunes (Marmara)", 22012001));
	        marmaraEyeSection.addDoctor(new Doctor("Dr. Bulent Celik (Marmara)", 22012002));
	        marmaraCardiologySection.addDoctor(new Doctor("Dr. Elif Yildirim (Marmara)", 22012003));
	        marmaraCardiologySection.addDoctor(new Doctor("Dr. Hasan Aydin (Marmara)", 22012004));
	        marmaraDermatologySection.addDoctor(new Doctor("Dr. Nehir Celik (Marmara)", 22012005));
	        marmaraDermatologySection.addDoctor(new Doctor("Dr. Arda Ucar (Marmara)", 22012006));

	        marmaraHospital.addSection(marmaraEyeSection);
	        marmaraHospital.addSection(marmaraCardiologySection);
	        marmaraHospital.addSection(marmaraDermatologySection);

	        Hospital anadoluHospital = new Hospital(1003, "Anadolu Hastanesi");

	        Section anadoluInternalMedicineSection = new Section(301, "Dahiliye");
	        Section anadoluDermatologySection = new Section(302, "Dermatoloji");
	        Section anadoluENTSection = new Section(303, "KBB");

	        anadoluInternalMedicineSection.addDoctor(new Doctor("Dr. Ayse Yilmaz (Anadolu)", 22013001));
	        anadoluInternalMedicineSection.addDoctor(new Doctor("Dr. Burak Can (Anadolu)", 22013002));
	        anadoluDermatologySection.addDoctor(new Doctor("Dr. Serkan Yilmaz (Anadolu)", 22013003));
	        anadoluDermatologySection.addDoctor(new Doctor("Dr. Gizem Erdem (Anadolu)", 22013004));
	        anadoluENTSection.addDoctor(new Doctor("Dr. Melis Akin (Anadolu)", 22013005));
	        anadoluENTSection.addDoctor(new Doctor("Dr. Baris Guzel (Anadolu)", 22013006));

	        anadoluHospital.addSection(anadoluInternalMedicineSection);
	        anadoluHospital.addSection(anadoluDermatologySection);
	        anadoluHospital.addSection(anadoluENTSection);
	        
	        clinic.getHospitals().put(istanbulHospital.getId(), istanbulHospital);
	        clinic.getHospitals().put(marmaraHospital.getId(), marmaraHospital);
	        clinic.getHospitals().put(anadoluHospital.getId(), anadoluHospital);



	        return clinic;
	    }

	 public static void runTerminalMode(Scanner scanner, CRS clinic) {
	        System.out.println("Terminal Modu Baslatildi.");
	        boolean exit = false;

	        while (!exit) {
	            System.out.println("\nSecenekler:");
	            System.out.println("1. Hasta Ekle");
	            System.out.println("2. Doktor Ekle");
	            System.out.println("3. Randevu Al");
	            System.out.println("4. Randevulari Goruntule");
	            System.out.println("5. Cikis");
	            System.out.print("Seciminiz: ");

	            int option = 0;
	            try {
	                option = scanner.nextInt();
	                scanner.nextLine(); 
	            } catch (Exception e) {
	                System.out.println("Gecersiz giris! Sayi giriniz.");
	                scanner.nextLine(); 
	                continue;
	            }

	            switch (option) {
	                case 1:
	                    addPatient(scanner, clinic);
	                    break;
	                case 2:
	                    addDoctor(scanner, clinic);
	                    break;
	                case 3:
	                    makeAppointment(scanner, clinic);
	                    break;
	                case 4:
	                    viewAppointments(clinic);
	                    break;
	                case 5:
	                    exit = true;
	                    System.out.println("Terminal Modundan Cikiliyor...");
	                    break;
	                default:
	                    System.out.println("Gecersiz se im!!!! Lutfen tekrar deneyin.");
	            }
	        }
	    }

	  public static void addPatient(Scanner scanner, CRS clinic) {
		  System.out.println("*******Hasta ekleme ekranı*********");
		 try {
			 System.out.println("Hasta ismi giriniz");
			 String isim=scanner.nextLine();
			 System.out.println("Hasta id no girin");
			 Long id= scanner.nextLong();
			 scanner.nextLine();
			 if(!clinic.getPatients().containsKey(id)) {
			 Patient patient=new Patient(isim,id);
			 clinic.getPatients().put(id, patient);
			 
			 System.out.println("Hasta kaydi basarilya yapildi");
			 System.out.println("Kaydedilen hasta: "+patient.toString());
			 
			 }
			 else {
				 System.out.println("kayit edilmek istenen hasta zaten kayitli!");
				 
			 }
			 
			 
			 
			  
		  }
	    catch(DuplicateInfoException e) {
	    	e.printStackTrace();
	    	
	    	
	    }
	    	
	    }

	  public static void addDoctor(Scanner scanner, CRS clinic) {
	        System.out.println("Doktor Ekleme Islemi");
	        System.out.println("hastane adi giriniz");
	        Section foundsec= null;
	        Hospital foundhos=null;
	        
	        
	        String hospitalName=scanner.nextLine();
	        
            HashMap<Integer,Hospital>map=clinic.getHospitals();
            LinkedList<Hospital> list= new LinkedList<Hospital>(map.values());
            
            for (Hospital h : list) {
				if(h.getName().equals(hospitalName)) {
					 foundhos= h;
					break;
					
				}
				
			}
            if(foundhos==null) {
            	System.out.println("Hastane bulunamadi");
            	return;
            }
            
            
            
            
            LinkedList<Section> l= foundhos.getSections();
            System.out.println("Kayitli bolumler");
            for (Section section : l) {
            	System.out.println(section.getName());
            	
			}
            System.out.println("bolum girin");
            String sec=scanner.nextLine();
            
            
            
            for (Section section : l) {
				if(section.getName().equals(sec)) {
					 foundsec= section;
					break;
					
				}
				
			}
            if(foundsec==null) {
            	System.out.println("bolum bulunamadı");
            	return;
            	
            }
            try {
            System.out.println("doktor ismi girin");
            String name= scanner.nextLine();
            System.out.println("id girin");
            Long id= scanner.nextLong();
            LinkedList<Doctor> listt=foundsec.getDoctors();
            for (Doctor doctor : listt) {
				boolean a=doctor.getName().equals(name);
				if(a==true) {
					System.out.println("doktor zaten listede var");
					throw new DuplicateInfoException();
					
					
				}
						
			}
            Doctor newdoc= new Doctor(name,id);
            foundsec.addDoctor(newdoc);
            System.out.println("Yeni Doktor kaydi basariyla yapildi ");
            System.out.println("Yeni Doktor:"+newdoc.toString());
            
            
            
            
            
            
            
            }
            catch(DuplicateInfoException e) {
            	
            	
            }
            
            
	    }

	    public static void makeAppointment(Scanner scanner, CRS clinic) {
	    	Doctor desireddoc=null;
	    	
	    	boolean found=false;
	        System.out.println("Randevu Alma Islemi");
	        long patientId = 0 ;
	        
	        try {
	        	System.out.println("hasta id girin");
	        	 patientId=scanner.nextLong();
	        	 scanner.nextLine();
	        	 
	        	
	        	 if(clinic.getPatients().containsKey(patientId)==false) {
	        		 throw new IDException();
	        		 
	        	 }
	        	
	        }
	        catch(IDException e) {
	        	System.out.println("Girdiginiz id bilgisi kayitli hastalar id listesinde yok!!!!");
	        	return;
	        	
	        	
	        }
	        System.out.println("Kayitli Hastaneler::::");
            LinkedList<Hospital> hoslist= new LinkedList<Hospital>(clinic.getHospitals().values());
	        for (Hospital hospital : hoslist) {
				System.out.println(hospital.getName());
				
			}	
	        	
	        	
	        	
	        
	        
	        System.out.println("hastane adi giriniz");
	        Section foundsec= null;
	        Hospital foundhos=null;
	        
	        
	        String hospitalName=scanner.nextLine();
	        
            HashMap<Integer,Hospital>map=clinic.getHospitals();
            LinkedList<Hospital> list= new LinkedList<Hospital>(map.values());
            
            for (Hospital h : list) {
				if(h.getName().equals(hospitalName)) {
					 foundhos= h;
					break;
					
				}
				
			
			}
            if( foundhos==null) {
            	System.out.println("Hastane bulunamadı");
            	return;
            }
            
            System.out.println(hospitalName+ "  bolumleri");
            LinkedList<Section> lst=foundhos.getSections();
            for (Section section : lst) {
				System.out.println(section.getName());
				
			}
            
            System.out.println("bolum girin: [ornek=Kardiyoloji]");
            String sec=scanner.nextLine();
            
            
            
            
            
            LinkedList<Section> l= foundhos.getSections();
            
            
            
            for (Section section : l) {
				if(section.getName().equals(sec)) {
					 foundsec= section;
					break;
					
				}
            }
            if(foundsec==null) {
            	System.out.println("Bolum bulunamadı");
            	return;
            	
            }
            int diplomaId = 0;
            
				
            int hospitalId= foundhos.getId();
            int sectionId= foundsec.getId();
            LinkedList<Doctor>doctorlist= foundhos.getSection(sectionId).getDoctors();
            System.out.println(foundhos.getName()+"  "+foundsec.getName()+"  bolumundeki doktorlar:::");
            for (Doctor d : doctorlist) {
				System.out.println(d.getName()+"  Diploma no  "+d.getDiplomaID());
				
			}
            try {
            	System.out.println("randevu almak istediginiz doktorun diploma no girin");
            	diplomaId=scanner.nextInt();
            	scanner.nextLine();
            	
            	boolean foundıd=false;
            	for (  Doctor doc : doctorlist) {
					if(doc.getDiplomaID().equals(diplomaId)) {
						foundıd=true;
						break;
						
					}
					
				}
            	if(foundıd=false) {
            		throw new IDException();
            		
            	}
            	
            	
            	
            	
            }
            catch(IDException e ) {
            	System.out.println("Verilen doktor idsi listede yok!!!");
            	return;
            	
            	
            }
            
            
	        
	        

	       

	        System.out.print("Randevu Tarihi ve Saati (yyyy-MM-dd HH:mm): [ornek= 2025-01-20 13:30]");
	        String datetime = scanner.nextLine();

	        try {
	            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
	            dateTimeFormat.setLenient(false);
	            Date date = dateTimeFormat.parse(datetime);

	            boolean success = clinic.makeRendezvous(patientId, hospitalId, sectionId, diplomaId, date);

	            if (success) {
	                System.out.println("Randevu basariyla alindi.");
	            } 
	            else {
	                System.out.println("Randevu alma basarisiz. Tarih uygun olmayabilir ya da kontenjan dolmus olabilir.");
	            }
	        }
	        
	       catch (ParseException e) {
	            System.out.println("Gecersiz tarih formati.. Lutfen tekrar deneyin.");
	        }
	    }

	    public static void viewAppointments(CRS clinic) {
	    	Patient pt = new Patient("aa",11);
	    	long id=pt.getID();
	    	
	    	if(clinic.getRendezvous().isEmpty()==true) {
	    		System.out.println("Henuz kayitli randevu yok");return;
	    		
	    	}
	        System.out.println("Randevu Listesi:");
	        LinkedList<Rendezvous> rlist= new LinkedList<>();
	        rlist= clinic.getRendezvous();
	        
	        
	        for(Rendezvous r:rlist) {
	        	System.out.println("Hasta  "+r.getPatient().getName()+ " Doktor  "+r.getDoctor().getName()+" Randevu tarihi "+r.getDatetime());
	        
	        }
	        
	        
	        
	        
	       
	        
	        
	        
	    }

}
