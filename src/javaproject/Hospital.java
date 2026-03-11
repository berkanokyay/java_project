package javaproject;

import java.io.Serializable;
import java.util.LinkedList;

public class Hospital implements Serializable{
	 
	private static final long serialVersionUID = 1L;
	private final int id;
	private String name;
	private LinkedList<Section> sections;
	
	public Hospital(int id, String name) {
		this.id=id;
		this.name=name;
		sections= new LinkedList<>();
		
	}
	public Section getSection(int id ){
		Section s = null;
		
		for (Section section : sections) {
			if(section.getId()==id) {
				s= section;
				break;
				
				
			}
		}
		return s;
		
		
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public LinkedList<Section> getSections() {
		return sections;
	}
	public void addSection(Section section) {
		if(this.sections.contains(section)==false) {
		this.sections.add(section);
		}
		else {
			System.out.println("Eklenmek istenen section zaten listede var");
		}
		
		
		
		
		
	}

}
