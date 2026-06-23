import config.koneksi;
import view.Login;

public class Main {

    public static void main(String[] args) {

        koneksi.getKoneksi();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {

                new Login().setVisible(true);

            }
        });

    }

}