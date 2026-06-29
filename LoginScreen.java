import javax.swing.*;
import java.awt.*;

/**
 * LoginScreen.java
 * Prototipe Sistem Login Application - TechCorp
 *
 * GUI dibangun menggunakan Java Swing dengan:
 * - JFrame sebagai window utama
 * - JPanel dengan GridLayout (3 baris, 2 kolom)
 * - ActionListener menggunakan Lambda Expression
 */
public class LoginScreen {

    public static void main(String[] args) {

        // ^=============================================
        // ^1. SETUP JFRAME (Window Utama)
        // ^=============================================
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Tampil di tengah layar
        frame.setResizable(false);

        // ^=============================================
        // ^2. SETUP JPANEL dengan GridLayout (3 baris, 2 kolom)
        // ^=============================================
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10)); // 3 baris, 2 kolom, hGap=10, vGap=10
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ^=============================================
        // ^3. BUAT KOMPONEN-KOMPONEN GUI
        // ^=============================================

        // Baris 1: Label Username + TextField Username
        JLabel labelUsername = new JLabel("Username:");
        JTextField fieldUsername = new JTextField();

        // ^Baris 2: Label Password + PasswordField
        JLabel labelPassword = new JLabel("Password:");
        JPasswordField fieldPassword = new JPasswordField(); // Pakai JPasswordField agar karakter tersembunyi

        // ^Baris 3: Label kosong (spacer) + Tombol Login
        JLabel labelKosong = new JLabel("");
        JButton btnLogin = new JButton("Login");

        // ^=============================================
        // ^4. SUSUN KOMPONEN KE DALAM PANEL (urutan GridLayout: kiri→kanan, atas→bawah)
        // ^=============================================
        panel.add(labelUsername); // Baris 1, Kolom 1
        panel.add(fieldUsername); // Baris 1, Kolom 2
        panel.add(labelPassword); // Baris 2, Kolom 1
        panel.add(fieldPassword); // Baris 2, Kolom 2
        panel.add(labelKosong);   // Baris 3, Kolom 1
        panel.add(btnLogin);      // Baris 3, Kolom 2

        // ^=============================================
        // ^5. CONTROLLER: ActionListener dengan Lambda Expression
        // ^=============================================
        btnLogin.addActionListener(e -> {

            // ^Sedot (Get) teks dari kolom username dan password
            String username = fieldUsername.getText();
            String password = new String(fieldPassword.getPassword()); // Konversi char[] → String

            // Logic Keamanan: validasi username dan password
            if (username.equals("admin") && password.equals("12345")) {
                // LOGIN BERHASIL
                JOptionPane.showMessageDialog(
                    frame,
                    "Login Berhasil! Selamat Datang!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                // ^LOGIN GAGAL
                JOptionPane.showMessageDialog(
                    frame,
                    "Login Gagal! Periksa kembali data Anda!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // ^=============================================
        // ^6. PASANG PANEL KE FRAME & TAMPILKAN
        // ^=============================================
        frame.add(panel);
        frame.setVisible(true);
    }
}