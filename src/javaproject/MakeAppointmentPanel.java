package javaproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MakeAppointmentPanel extends JPanel {
 
	private static final long serialVersionUID = 1L;
//HASTA RANDVU ALMA PANELI
	public MakeAppointmentPanel(CRS clinic) {
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Hasta Seç:"));
        JComboBox<Long> patientComboBox = new JComboBox<>();
        for (Long patientId : clinic.getPatients().keySet()) {
            patientComboBox.addItem(patientId);
        }
        add(patientComboBox);

        add(new JLabel("Doktor Seç:"));
        JComboBox<String> doctorComboBox = new JComboBox<>();
        for (Hospital hospital : clinic.getHospitals().values()) {
            for (Section section : hospital.getSections()) {
                for (Doctor doctor : section.getDoctors()) {
                    doctorComboBox.addItem(doctor.getName());
                }
            }
        }
        add(doctorComboBox);

        add(new JLabel("Randevu Tarihi (yyyy-MM-dd):"));
        JTextField dateField = new JTextField();
        add(dateField);

        JButton makeAppointmentButton = new JButton("Randevu Al");
        JButton clearButton = new JButton("Temizle");
        add(makeAppointmentButton);
        add(clearButton);
        


        makeAppointmentButton.addActionListener(e -> {
            try {
                Long selectedPatientId = (Long) patientComboBox.getSelectedItem();
                String selectedDoctorName = (String) doctorComboBox.getSelectedItem();
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                dateFormat.setLenient(false);
                Date selectedDate = dateFormat.parse(dateField.getText().trim());

                Doctor selectedDoctor = null;
                for (Hospital hospital : clinic.getHospitals().values()) {
                    for (Section section : hospital.getSections()) {
                        for (Doctor doctor : section.getDoctors()) {
                            if (doctor.getName().equals(selectedDoctorName)) {
                                selectedDoctor = doctor;
                                break;
                            }
                        }
                    }
                }

                if (selectedDoctor != null) {
                    boolean success = selectedDoctor.getSchedule().addRendezvous(
                        clinic.getPatients().get(selectedPatientId),
                        selectedDate
                    );

                    if (success) {
                        JOptionPane.showMessageDialog(MakeAppointmentPanel.this, "Randevu başarıyla alındı!");
                    } else {
                        JOptionPane.showMessageDialog(MakeAppointmentPanel.this, "Randevu alma başarısız! Tarih uygun olmayabilir veya kontenjan dolmuş olabilir.");
                    }
                } else {
                    JOptionPane.showMessageDialog(MakeAppointmentPanel.this, "Seçilen doktor bulunamadı!");
                }
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(MakeAppointmentPanel.this, "Lütfen geçerli bir tarih girin (yyyy-MM-dd formatında)!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MakeAppointmentPanel.this, "Bir hata oluştu: " + ex.getMessage());
            }
        });

        clearButton.addActionListener(e -> {
            patientComboBox.setSelectedIndex(0);
            doctorComboBox.setSelectedIndex(0);
            dateField.setText("");
        });
    }
}

