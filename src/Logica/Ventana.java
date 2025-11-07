package Logica;

import java.util.ArrayList;
import java.util.List;

public class Ventana {

    private List<Post> post;

    public Ventana() {
        this.post = new ArrayList<>();
    }

    public List<Post> getPost() {
        return post;
    }

    public void Publicar(String usuario){
        for(Post p: getPost()){
            if(usuario.equalsIgnoreCase(p.getUsuario())){
                p.verPost();
            }
        }
    }

    public List<Post> buscar(String contenido){
        for(Post p: getPost()){
            if(contenido.equalsIgnoreCase(p.getTexto())){
                System.out.println("Texto encontrado");
            }else{
                System.out.println("texto no encontrado");
            }
        }
        return post;
    }

    public List<Post> buscarUsuario(String usuario){
        for(Post p: getPost()){
            if(usuario.equalsIgnoreCase(p.getUsuario())){
                System.out.println("Usuario encontrado");
            }
        }
        return post;
    }
}
