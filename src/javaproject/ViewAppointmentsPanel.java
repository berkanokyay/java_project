package javaproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.LinkedList;

public class ViewAppointmentsPanel extends JPanel {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ViewAppointmentsPanel(CRS clinic) {
        setLayout(new BorderLayout());

       
        String[] columnNames = {"Tarih", "Hasta Adi", "Doktor Adi", "Hastane Adi"};

        
        LinkedList<Rendezvous> rendezvousList = clinic.getRendezvous();
        if (rendezvousList == null || rendezvousList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hic randevu bulunamadi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Object[][] data = new Object[rendezvousList.size()][4];
        
        for (int i = 0; i < rendezvousList.size(); i++) {
            Rendezvous rendezvous = rendezvousList.get(i);
            data[i][0] = rendezvous.getDatetime().toString();
            data[i][1] = rendezvous.getPatient().getName();
            data[i][2] = rendezvous.getDoctor().getName();
            data[i][3] = findHospitalNameByDoctor(clinic, rendezvous.getDoctor());
        }

       
        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);
    }

    private String findHospitalNameByDoctor(CRS clinic, Doctor doctor) {
        for (Hospital hospital : clinic.getHospitals().values()) {
            for (Section section : hospital.getSections()) {
            	
            	
                if (section.getDoctors().contains(doctor)) {
                    return hospital.getName();
                }
            }
        }
        return "Bilinmiyor";
    }
}
