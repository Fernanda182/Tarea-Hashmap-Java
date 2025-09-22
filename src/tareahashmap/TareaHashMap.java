/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareahashmap;
import java.util.HashMap;
/**
 *
 * @author ferch
 */
public class TareaHashMap {
    public static void main(String[] args) {
        // TODO code application logic here
    HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("Nombre", "Fernanda");
        informacionPersonal.put("Edad", 30);
        informacionPersonal.put("Ciudad", "Ibarra");

        informacionPersonal.put("Ciudad", "Quito");
        informacionPersonal.put("Profesion", "Ingeniera");

         if (!informacionPersonal.containsKey("Telefono")) {
         informacionPersonal.putIfAbsent("Telefono", "099-456-4789");
        }

        informacionPersonal.remove("Edad");

        System.out.println("Contenido final del HashMap:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + ": " + informacionPersonal.get(clave));
        }
    }
}