package Main;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import View.FrameDangNhap;

public class Main {

    public static void main(String[] args) {
        // Thiết lập Look and Feel
        try {
            boolean nimbusFound = false;
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    nimbusFound = true;
                    break;
                }
            }
            if (!nimbusFound) {
                javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrameDangNhap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        // Khởi tạo và hiển thị FrameDangNhap trong EDT
        java.awt.EventQueue.invokeLater(() -> {
            try {
                FrameDangNhap dn = new FrameDangNhap();
                dn.setVisible(true);
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(null, "Lỗi khởi tạo cửa sổ đăng nhập: " + e.getMessage(), "Lỗi", javax.swing.JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                System.exit(1);
            }
        });
    }
}