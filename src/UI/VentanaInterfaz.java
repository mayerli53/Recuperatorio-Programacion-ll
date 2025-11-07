package UI;

import Logica.Post;
import Logica.Ventana;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaInterfaz extends JFrame {
    private Ventana ventana;
    private JTextArea usuarioT, textoT, buscarT, derecho;

    public VentanaInterfaz(Ventana ventana){
        this.ventana = ventana;
        setTitle("Ventana");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(1,1,400,500);

        JLabel usuario = new JLabel("Usuario: ");
        usuario.setBounds(10,10,100,20);
        usuarioT = new JTextArea();
        usuarioT.setBounds(70,10,100,20);

        JLabel texto = new JLabel("Texto");
        texto.setBounds(10,50,100,20);
        textoT = new JTextArea();
        textoT.setBounds(70,50,100,20);


        JButton publicar = new JButton("Publicar");
        publicar.setBounds(90,100,100,25);


        JLabel buscar = new JLabel("Buscar: ");
        buscar.setBounds(20,170,100,20);
        buscarT = new JTextArea();
        buscarT.setBounds(70,170,100,20);


        JButton ver = new JButton("Ver");
        ver.setBounds(70,220,100,20);

        derecho = new JTextArea();
        derecho.setBounds(300,10,600,300);


        publicar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Publicar();

            }
        });

        ver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Ver();
            }
        });

        add(panel);
        panel.add(usuarioT);
        panel.add(usuario);
        panel.add(texto);
        panel.add(textoT);
        panel.add(publicar);
        panel.add(buscar);
        panel.add(buscarT);
        panel.add(ver);
        panel.add(derecho);

        setVisible(true);
    }

    private void Publicar(){
        String user = usuarioT.getText();
        String texto = textoT.getText();

            derecho.setText("User: "+user+" Texto: "+texto);
        ventana.Publicar(user);


    }

    private void Ver(){
        String user = usuarioT.getText();

            ventana.buscarUsuario(user);
            //derecho.setText();
    }


    public static void main(String[] args){
    }
}
