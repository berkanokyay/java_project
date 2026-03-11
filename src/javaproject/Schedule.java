package javaproject;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;

public class Schedule implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Doctor doctor;
	
	
	private LinkedList<Rendezvous> sessions;
	private int maxPatientPerDay=10;
	public Schedule() {
		sessions= new LinkedList<>();
		
	}
	public boolean addRendezvous(Patient p, Date desired) {
	    boolean oncetarih = false;
	    boolean limitasimi = false;
	    Calendar cur = Calendar.getInstance();
	    if(desired.before(cur.getTime())) {
	    	return false;
	    }
	    for (Rendezvous r: sessions) {
			if(r.getDatetime().equals(desired)) {
				return false;
				
			}
		}
	   
	    
        //MAX PATİENT PERDAY SINIRI ASILMAMASI ICIN GEREKLI KOD
	    Calendar calendar = Calendar.getInstance();
	    calendar.setTime(desired);
	    calendar.set(Calendar.HOUR_OF_DAY, 0);
	    calendar.set(Calendar.MINUTE, 0);
	    calendar.set(Calendar.SECOND, 0);
	    calendar.set(Calendar.MILLISECOND, 0);

	    Calendar realcalendar = Calendar.getInstance();
	    realcalendar.set(Calendar.HOUR_OF_DAY, 0);
	    realcalendar.set(Calendar.MINUTE, 0);
	    realcalendar.set(Calendar.SECOND, 0);
	    realcalendar.set(Calendar.MILLISECOND, 0);

	    Date real = realcalendar.getTime();

	    // TARİH KONTROLU 
	    if (desired.before(real)) {
	        oncetarih = true;
	        return false;
	    }

	    Calendar testcal = Calendar.getInstance();
	    HashMap<Date, Integer> map = new HashMap<>();

	    for (Rendezvous rendezvous : sessions) {
	        Date s = rendezvous.getDatetime();
	        testcal.setTime(s);
	        testcal.set(Calendar.HOUR_OF_DAY, 0);
	        testcal.set(Calendar.MINUTE, 0);
	        testcal.set(Calendar.SECOND, 0);
	        testcal.set(Calendar.MILLISECOND, 0);

	        Date testdate = testcal.getTime();

	        map.putIfAbsent(testdate, 0);
	        
	        map.replace(testdate, map.get(testdate),map.get(testdate)+1);
	        
	       
	        

	        if (map.get(testdate) > this.maxPatientPerDay) {
	            return false;
	        }
	    }

	    

	    Rendezvous ren = new Rendezvous(desired, this.doctor, p);
	    this.sessions.add(ren);
	    return true;
	}

	public void setSessions(LinkedList<Rendezvous> sessions) {
		this.sessions = sessions;
	}
		public void setDoctor(Doctor doctor) {
			this.doctor = doctor;
		}
		public LinkedList<Rendezvous> getSessions(){
			
			return sessions;
			
		}
		
		
}