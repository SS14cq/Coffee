/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

/**
 *
 * @author sarit
 */
public class Barista implements Observer {
    private String nombre;
    private String id;

    public Barista(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }
    
    @Override
    public void update(String mensaje) {
        System.out.println("Notificacón para "+ nombre + " Id: "+id+ mensaje); 
    }
    
}
