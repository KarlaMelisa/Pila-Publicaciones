import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Principal;
    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextArea txtMensaje;
    private JButton registrarMensajeButton;
    private JTextArea txtListado;

    private Pila stack= new Pila();

    public Ventana(){
        registrarMensajeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int codigo= Integer.parseInt(txtCodigo.getText());
                String titulo= txtTitulo.getText();
                String mensaje= txtMensaje.getText();
                Publicacion obj= new Publicacion(codigo,titulo,mensaje);

                stack.push(obj);
                txtListado.setText(stack.toString());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
