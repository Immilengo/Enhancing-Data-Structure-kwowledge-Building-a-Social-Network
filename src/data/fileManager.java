package src.data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.List;

import src.model.post;
import src.model.user;

public class fileManager {
    
    public static void saveNetwork(socialNetwork network, String filename) throws IOException{
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))){
            oos.writeObject(network);            
        }
    }

    public static socialNetwork loadNetwork(String filename) throws IOException, ClassNotFoundException{
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))){
            return (socialNetwork) ois.readObject();
        }
    }

    public static void exportUserData(user use, socialNetwork network, String filname) throws IOException{
        try(PrintWriter writer = new PrintWriter(new FileWriter(filname))){
            writer.println("Perfil do Usuário");
            writer.println("ID: " + use.getId());
            writer.println("Username: " + use.getUserName());
            writer.println("Interesses: " + String.join(", ", use.getInterests()));
            
            writer.println("\n===   AMIGOS  ===");
            //Metodos dos Grrafos por implementar

            writer.println("\n===   POSTAGENS   ===");
            //Métodos de post e network por implementar
            //List<post> userPosts = network.getPostsByUser(user.getId());

        }
    }
}
