package javaproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddPatientPanel extends JPanel {
    
	private static final long serialVersionUID = 1L;
	private JTextField nameField;
    private JTextField idField;

    public AddPatientPanel(CRS clinic) {
        setLayout(new GridLayout(3, 2, 10, 10));

        // HASTA BILGILERI ICIN GIRIS EKRANI
        add(new JLabel("Hasta Adi:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("TC Kimlik No:"));
        idField = new JTextField();
        add(idField);

        JButton addButton = new JButton("Ekle");
        JButton clearButton = new JButton("Temizle");
        add(addButton);
        add(clearButton);

        
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String idText = idField.getText().trim();

                try {
                    long nationalId = Long.parseLong(idText);
                    if (!name.isEmpty()) {
                        Patient newPatient = new Patient(name, nationalId);
                        clinic.getPatients().put(nationalId, newPatient);
                        JOptionPane.showMessageDialog(AddPatientPanel.this, "Hasta basariyla eklendi!");
                    } 
                    
                    else {
                        JOptionPane.showMessageDialog(AddPatientPanel.this, "Hasta adi bos olamaz!");
                    }
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(AddPatientPanel.this, "TC Kimlik No gecerli bir sayı olmalıdır!");
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                idField.setText("");
            }
        });
    }
}
