import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;


public class Form extends JFrame{
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormInput());
        
        }
}


class FormInput extends JFrame{
      JTextField txtNama,txtTgl,txtNoDaftar,txtTelp, txtEmail;
      JTextArea txtAlamat;


      public FormInput(){
        setTitle("Form Daftar Ulang");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 230, 235));
        setLayout(null);


        // styling font
        Font fontLabel = new Font("Arial", Font.BOLD, 14);

        // input
        JLabel l1 = new JLabel("Nama Lengkap"); 
        l1.setBounds(40, 30, 150, 25); 
        l1.setFont(fontLabel); add(l1);
        txtNama = new JTextField(); 
        txtNama.setBounds(200, 30, 250, 25); 
        add(txtNama);

        JLabel l2 = new JLabel("Tanggal Lahir"); 
        l2.setBounds(40, 70, 150, 25);
        l2.setFont(fontLabel); add(l2);
        txtTgl = new JTextField(); 
        txtTgl.setBounds(200, 70, 250, 25);
        add(txtTgl);

        JLabel l3 = new JLabel("Nomor Pendaftaran"); 
        l3.setBounds(40, 110, 150, 25); 
        l3.setFont(fontLabel); 
        add(l3);
        txtNoDaftar = new JTextField(); 
        txtNoDaftar.setBounds(200, 110, 250, 25); 
        add(txtNoDaftar);

        JLabel l4 = new JLabel("No. Telp"); 
        l4.setBounds(40, 150, 150, 25); 
        l4.setFont(fontLabel); 
        add(l4);
        txtTelp = new JTextField(); 
        txtTelp.setBounds(200, 150, 250, 25); 
        add(txtTelp);

        JLabel l5 = new JLabel("Alamat"); 
        l5.setBounds(40, 190, 150, 25); 
        l5.setFont(fontLabel); 
        add(l5);
        txtAlamat = new JTextArea(); 
        txtAlamat.setLineWrap(true);
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        scrollAlamat.setBounds(200, 190, 250, 60); add(scrollAlamat);

        JLabel l6 = new JLabel("E-mail"); 
        l6.setBounds(40, 270, 150, 25); 
        l6.setFont(fontLabel); 
        add(l6);
        txtEmail = new JTextField(); 
        txtEmail.setBounds(200, 270, 250, 25); 
        add(txtEmail);

        //tombol submit
        Button btnSubmit = new Button("Submit");
        btnSubmit.setBounds(200, 320, 100, 30);
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnSubmit);

        btnSubmit.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){

                if (txtNama.getText().isEmpty()
                    ||txtTgl.getText().isEmpty()|| 
                    txtNoDaftar.getText().isEmpty() 
                    ||txtTelp.getText().isEmpty()|| 
                    txtAlamat.getText().isEmpty()
                    ||txtEmail.getText().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(null, "Semua kolom harus terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    // Dialog Konfirmasi
                    int jawab = JOptionPane.showConfirmDialog(null, "Apakah anda yakin data yang Anda isi sudah benar?", "Konfirmasi", JOptionPane.OK_CANCEL_OPTION);
                    
                    if (jawab == JOptionPane.OK_OPTION) {
                        tampilkanData();
                        dispose(); // menutup forms
                    }
                }
            }
        });

        setVisible(true);
    }
    
    void tampilkanData(){
        JFrame frameHasil= new JFrame("Berikut Data Anda");
        frameHasil.setSize(500, 450);
        frameHasil.setLocationRelativeTo(null);
        frameHasil.setLayout(null);
        frameHasil.getContentPane().setBackground(new Color(210, 215, 225));
        //panel
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBounds(40, 60, 400, 300);
        panel.setBorder(BorderFactory.createLineBorder(new Color(150, 180,210), 2));
        panel.setLayout(null);
        panel.setLayout(null);

        String[][] data={
            {"Nama Lengkap", txtNama.getText()},
            {"Tanggal Lahir", txtTgl.getText()},
            {"Nomor Pendaftaran", txtNoDaftar.getText()},
            {"No. Telp", txtTelp.getText()},
            {"Alamat", txtAlamat.getText()},
            {"E-mail", txtEmail.getText()}
        };

        int y = 20;
        Font fData = new Font("Monospaced", Font.PLAIN, 14);
        for(String[] d : data){
            JLabel lblKey = new JLabel(d[0]);
            lblKey.setBounds(20, y, 160, 20);
            lblKey.setFont(fData);

            JLabel lblPemisah = new JLabel(":");
            lblPemisah.setBounds(180, y, 10, 20);
            lblPemisah.setFont(fData);

            JLabel lblValue = new JLabel(d[1]);
            lblValue.setBounds(195, y, 200, 20);
            lblValue.setFont(fData);

            panel.add(lblKey);
            panel.add(lblPemisah);
            panel.add(lblValue);
            y += 25;
        }

        frameHasil.add(panel);
        frameHasil.setVisible(true);


    }
}
        
