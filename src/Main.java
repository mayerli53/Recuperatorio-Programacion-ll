import Logica.Post;
import Logica.Ventana;
import UI.VentanaInterfaz;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Ventana ventana = new Ventana();

        Post post1 = new Post("Hola","Sofia",50);
        post1.verPost();
        ventana.Publicar("Sofia");
        ventana.buscarUsuario("sofia");
        ventana.buscar("Hola");


        new VentanaInterfaz(ventana);
    }
}