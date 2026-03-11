package javaproject;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class MainFrame extends JFrame {
    static final long serialVersionUID = 1L;
	private CRS clinic; 

    public MainFrame() {
        this.clinic = new CRS(); 
        initializeSampleData(); 
        initialize(); 
    }
    //HAstane ICIN BASLANGIC VERİLERİ 
    public void initializeSampleData() {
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
    }



    public CRS getClinic() {
		return clinic;
	}
	
	private void initialize() {
        setTitle("Klinik Rezervasyon Sistemi");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menu = new JMenu("Secenekler");
        menuBar.add(menu);

        JMenuItem addPatientMenuItem = new JMenuItem("Hasta Kayit");
        JMenuItem makeAppointmentMenuItem = new JMenuItem("Randevu Al");
        JMenuItem viewAppointmentsMenuItem = new JMenuItem("Randevulari Goruntule");
        JMenuItem addDoctorMenuItem = new JMenuItem("Doktor Ekle");
        JMenuItem exitMenuItem = new JMenuItem("Cikis");

        
        
        menu.add(addPatientMenuItem);
        menu.add(makeAppointmentMenuItem);
        menu.add(viewAppointmentsMenuItem);
        menu.add(addDoctorMenuItem);
        menu.addSeparator();
        menu.add(exitMenuItem);

        JPanel mainPanel = new JPanel();
        mainPanel.add(new JLabel("Klinik Rezervasyon Sistemine Hos Geldiniz!"));
        add(mainPanel);
         addPatientMenuItem.addActionListener(e -> {
            JFrame addPatientFrame = new JFrame("Hasta Ekle");
            addPatientFrame.setContentPane(new AddPatientPanel(clinic));
            addPatientFrame.setSize(400, 200);
            addPatientFrame.setLocationRelativeTo(null);
            addPatientFrame.setVisible(true);
        });

        makeAppointmentMenuItem.addActionListener(e -> {
            JFrame makeAppointmentFrame = new JFrame("Randevu Al");
            makeAppointmentFrame.setContentPane(createMakeAppointmentPanel());
            makeAppointmentFrame.setSize(500, 500);
            makeAppointmentFrame.setLocationRelativeTo(null);
            makeAppointmentFrame.setVisible(true);
        });

        viewAppointmentsMenuItem.addActionListener(e -> {
            JFrame viewAppointmentsFrame = new JFrame("Randevulari Goruntule");
            viewAppointmentsFrame.setContentPane(new ViewAppointmentsPanel(clinic));
            viewAppointmentsFrame.setSize(600, 400);
            viewAppointmentsFrame.setLocationRelativeTo(null);
            viewAppointmentsFrame.setVisible(true);
        });
             addDoctorMenuItem.addActionListener(e -> {
            JFrame addDoctorFrame = new JFrame("Doktor Ekle");
            JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10)); 

            JComboBox<String> hospitalComboBox = new JComboBox<>();
            populateHospitalComboBox(hospitalComboBox);
            panel.add(new JLabel("Hastane Sec:"));
            panel.add(hospitalComboBox);

            JComboBox<String> sectionComboBox = new JComboBox<>();
            hospitalComboBox.addActionListener(event -> populateSectionComboBoxBasedOnHospital(hospitalComboBox, sectionComboBox));
            panel.add(new JLabel("Bolum Sec:"));
            panel.add(sectionComboBox);
            JTextField doctorNameField = new JTextField();
            panel.add(new JLabel("Doktor Adi:"));
            panel.add(doctorNameField);
            JTextField doctorIdField = new JTextField();
            panel.add(new JLabel("Doktor Kimlik No:"));
            panel.add(doctorIdField);
            JButton addDoctorButton = new JButton("Doktor Ekle");
            JButton clearButton = new JButton("Temizle");
            panel.add(addDoctorButton);
            panel.add(clearButton);

            addDoctorButton.addActionListener(event -> {
                String selectedHospital = (String) hospitalComboBox.getSelectedItem();
                String selectedSection = (String) sectionComboBox.getSelectedItem();
                String doctorName = doctorNameField.getText().trim();
                String doctorIdText = doctorIdField.getText().trim();

                if (selectedHospital == null || selectedSection == null || doctorName.isEmpty() || doctorIdText.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "Lutfen tum alanlari doldurun!");
                    return;
                }

                try {
                    long doctorId = Long.parseLong(doctorIdText);

                    for (Hospital hospital : clinic.getHospitals().values()) {
                        if (hospital.getName().equals(selectedHospital)) {
                            for (Section section : hospital.getSections()) {
                                if (section.getName().equals(selectedSection)) {
                                    Doctor newDoctor = new Doctor(doctorName, doctorId);
                                    section.addDoctor(newDoctor);
                                    JOptionPane.showMessageDialog(panel, "Doktor basariyla eklendi!");
                                    return;
                                }
                            }
                        }
                    }

                    JOptionPane.showMessageDialog(panel, "Bolum bulunamadi!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, " Kimlik No gecerli bir sayi olmalidir!");
                }
            });

            clearButton.addActionListener(event -> {
                hospitalComboBox.setSelectedIndex(0);
                sectionComboBox.removeAllItems();
                doctorNameField.setText("");
                doctorIdField.setText("");
            });

            addDoctorFrame.setContentPane(panel);
            addDoctorFrame.setSize(400, 300);
            addDoctorFrame.setLocationRelativeTo(null);
            addDoctorFrame.setVisible(true);
        });


        exitMenuItem.addActionListener(e -> System.exit(0));
    }
    private JPanel createAddDoctorPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JComboBox<String> sectionComboBox = new JComboBox<>();
        populateSectionComboBox(sectionComboBox);
        panel.add(new JLabel("Bolum Sec:"));
        panel.add(sectionComboBox);

        JTextField doctorNameField = new JTextField();
        panel.add(new JLabel("Doktor Adi:"));
        panel.add(doctorNameField);

        JTextField doctorIdField = new JTextField();
        panel.add(new JLabel("Doktor Kimlik No:"));
        panel.add(doctorIdField);

        JButton addDoctorButton = new JButton("Doktor Ekle");
        panel.add(addDoctorButton);

        JButton clearButton = new JButton("Temizle");
        panel.add(clearButton);

        addDoctorButton.addActionListener(e -> {
            String selectedSection = (String) sectionComboBox.getSelectedItem();
            String doctorName = doctorNameField.getText().trim();
            String doctorIdText = doctorIdField.getText().trim();

            try {
                long doctorId = Long.parseLong(doctorIdText);

                for (Hospital hospital : clinic.getHospitals().values()) {
                    for (Section section : hospital.getSections()) {
                        if (section.getName().equals(selectedSection)) {
                            Doctor newDoctor = new Doctor(doctorName, doctorId);
                            newDoctor.getSchedule().setDoctor(newDoctor);
                            section.addDoctor(newDoctor);
                            JOptionPane.showMessageDialog(panel, "Doktor basariyla eklendi.");
                            return;
                        }
                    }
                }

                JOptionPane.showMessageDialog(panel, "Bolum bulunamadi!");
            }
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Kimlik No gecerli bir sayı olmalidir!");
            }
        });

        clearButton.addActionListener(e -> {
            doctorNameField.setText("");
            doctorIdField.setText("");
            sectionComboBox.setSelectedIndex(0);
        });

        return panel;
    }


    private JPanel createMakeAppointmentPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        JComboBox<Long> patientComboBox = new JComboBox<>();
        for (Long patientId : clinic.getPatients().keySet()) {
            patientComboBox.addItem(patientId);
        }
        panel.add(new JLabel("Hasta Sec:"));
        panel.add(patientComboBox);
        JComboBox<String> hospitalComboBox = new JComboBox<>();
        populateHospitalComboBox(hospitalComboBox);
        panel.add(new JLabel("Hastane Sec:"));
        panel.add(hospitalComboBox);

        JComboBox<String> sectionComboBox = new JComboBox<>();
        hospitalComboBox.addActionListener(e -> populateSectionComboBoxBasedOnHospital(hospitalComboBox, sectionComboBox));
        panel.add(new JLabel("Bolum Sec:"));
        panel.add(sectionComboBox);
        JComboBox<String> doctorComboBox = new JComboBox<>();
        sectionComboBox.addActionListener(e -> populateDoctorComboBoxBasedOnSection(sectionComboBox, doctorComboBox));
        panel.add(new JLabel("Doktor Sec:"));
        panel.add(doctorComboBox);
        JTextField dateField = new JTextField();
        panel.add(new JLabel("Randevu Tarihi (yyyy-MM-dd):"));
        panel.add(dateField);

        JTextField timeField = new JTextField();
        panel.add(new JLabel("Randevu Saati (HH:mm):"));
        panel.add(timeField);

        
        JButton makeAppointmentButton = new JButton("Randevu Al");
        panel.add(makeAppointmentButton);
        JButton clearButton = new JButton("Temizle");
        panel.add(clearButton);

        makeAppointmentButton.addActionListener(e -> {
            String selectedHospital = (String) hospitalComboBox.getSelectedItem();
            String selectedSection = (String) sectionComboBox.getSelectedItem();
            String selectedDoctorName = (String) doctorComboBox.getSelectedItem();

            if (selectedHospital == null || selectedSection == null || selectedDoctorName == null) {
                JOptionPane.showMessageDialog(panel, "Lutfen tum secimleri yapin!");
                return;
            }

            Doctor selectedDoctor = null;
            for (Hospital hospital : clinic.getHospitals().values()) {
            	
                if (hospital.getName().equals(selectedHospital)) {
                    for (Section section : hospital.getSections()) {
                    	
                        if (section.getName().equals(selectedSection)) {
                            for (Doctor doctor : section.getDoctors()) {
                            	
                            	
                                if (doctor.getName().equals(selectedDoctorName)) {
                                    selectedDoctor = doctor;
                                    
                                    break;
                                }
                            }
                        }
                    }
                }
            }

            if (selectedDoctor == null) {
                JOptionPane.showMessageDialog(panel, "Secilen doktor bulunamadi!");
                return;
            }

            handleMakeAppointmentWithHospital(patientComboBox, hospitalComboBox, sectionComboBox, doctorComboBox, dateField, timeField);

        });


        clearButton.addActionListener(e -> {
            patientComboBox.setSelectedIndex(0);
            hospitalComboBox.setSelectedIndex(0);
            sectionComboBox.removeAllItems();
            doctorComboBox.removeAllItems();
            dateField.setText("");
            timeField.setText("");
        });

        return panel;
    }

    private void populateHospitalComboBox(JComboBox<String> hospitalComboBox) {
        hospitalComboBox.removeAllItems();
        for (Hospital hospital : clinic.getHospitals().values()) {
            hospitalComboBox.addItem(hospital.getName());
        }
    }
    private void populateDoctorComboBoxBasedOnSection(JComboBox<String> sectionComboBox, JComboBox<String> doctorComboBox) {
        doctorComboBox.removeAllItems();
        String selectedSection = (String) sectionComboBox.getSelectedItem();
        for (Hospital hospital : clinic.getHospitals().values()) {
        	
            for (Section section : hospital.getSections()) {
            	
                if (section.getName().equals(selectedSection)) {
                    for (Doctor doctor : section.getDoctors()) {
                    	
                    	
                    	
                        doctorComboBox.addItem(doctor.getName());
                    }
                }
            }
        }
    }


    private void populateSectionComboBoxBasedOnHospital(JComboBox<String> hospitalComboBox, JComboBox<String> sectionComboBox) {
        sectionComboBox.removeAllItems();
        String selectedHospital = (String) hospitalComboBox.getSelectedItem();
        for (Hospital hospital : clinic.getHospitals().values()) {
            if (hospital.getName().equals(selectedHospital)) {
                for (Section section : hospital.getSections()) {
                    sectionComboBox.addItem(section.getName());
                }
            }
        }
    }
    private void populateSectionComboBox(JComboBox<String> sectionComboBox) {
        sectionComboBox.removeAllItems();
        for (Hospital hospital : clinic.getHospitals().values()) {
        	
            for (Section section : hospital.getSections()) {
                sectionComboBox.addItem(section.getName());
            }
        }
    }

    private void handleMakeAppointmentWithHospital(JComboBox<Long> patientComboBox, JComboBox<String> hospitalComboBox, JComboBox<String> sectionComboBox, JComboBox<String> doctorComboBox, JTextField dateField, JTextField timeField) {
        try {
            Long selectedPatientId = (Long) patientComboBox.getSelectedItem();
            String selectedHospital = (String) hospitalComboBox.getSelectedItem();
            String selectedSection = (String) sectionComboBox.getSelectedItem();
            String selectedDoctorName = (String) doctorComboBox.getSelectedItem();
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            dateTimeFormat.setLenient(false);
            Date selectedDateTime = dateTimeFormat.parse(dateField.getText().trim() + " " + timeField.getText().trim());

            Integer hospitalId = null;
            Integer sectionId = null;
            Integer doctorId = null;

            for (Hospital hospital : clinic.getHospitals().values()) {
                if (hospital.getName().equals(selectedHospital)) {
                    hospitalId = hospital.getId();
                    for (Section section : hospital.getSections()) {
                        if (section.getName().equals(selectedSection)) {
                            sectionId = section.getId();
                            for (Doctor doctor : section.getDoctors()) {
                                if (doctor.getName().equals(selectedDoctorName)) {
                                    doctorId = (int) doctor.getDiplomaID();
                                    break;
                                }
                            }
                        }
                    }
                }
            }

            if (hospitalId != null && sectionId != null && doctorId != null) {
                boolean success = clinic.makeRendezvous(selectedPatientId, hospitalId, sectionId, doctorId, selectedDateTime);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Randevu basariyla alindi");
                } else {
                    JOptionPane.showMessageDialog(this, "Randevu alma basarisiz oldu. Tarih veya saat uygun olmayabilir ya da kontenjan dolmus olabilir.");
                }
            } 
            
            else {
                JOptionPane.showMessageDialog(this, "Secilen doktor, bolum veya hastane bulunamadi!");
            }
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Lutfen gecerli bir tarih ve saat girin (yyyy-MM-dd HH:mm formatinda)!");
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Bir hata olustu: " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
    	
            String[] options = {"GUI Modu", "Terminal Modu"};
            int choice = JOptionPane.showOptionDialog(
                null,
                "Proje Modu Seciniz:",
                "Mod Secimi",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
            );

            if (choice == 0) {
                
                SwingUtilities.invokeLater(() -> {
                    MainFrame mainFrame = new MainFrame();
                    mainFrame.setVisible(true);
                });
            } else if (choice == 1) {
               
                Scanner scanner = new Scanner(System.in);
                CRS clinic = Terminal.initializeSampleData(); 
                Terminal.runTerminalMode(scanner, clinic);
            } else {
                System.out.println("Geçersiz seçim. Program sonlandırılıyor.");
            }
        
    }
 
    

}