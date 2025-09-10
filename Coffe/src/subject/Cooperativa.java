package subject;


import java.util.ArrayList;
import java.util.List;
import observer.Barista;
import observer.Observer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sarit
 */
public class Cooperativa implements Subject {
    private List<Observer> baristas;

    public Cooperativa() {
        this.baristas = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        baristas.add(o);
        System.out.println("Se ha suscrito un nuevo barista");
    }

    @Override
    public void removeObserver(Observer o) {
    baristas.remove(o);
    if (o instanceof Barista) {
        Barista b = (Barista) o;
        System.out.println("Se ha eliminado a un barista: " + b.getNombre() + " (ID: " + b.getId() + ")");
    } else {
        System.out.println("Se ha eliminado un barista");
    }
}

    @Override
    public void notifyObservers(String mensaje) {
        for(Observer b : baristas){
            b.update(mensaje);
        }
    }
    
    public void registerMicrolote(String varietal, String nota, String origen, String altura, String productor, int cantidad){
        if (cantidad == 50) {   
        String mensaje = "\n Nuevo microlote listo para distribución:\n" +
                "Varietal: " + varietal +
                "\nNotas: " + nota +
                "\nOrigen: " + origen +
                "\nAltura: " + altura +
                "\nProductor: " + productor +
                "\nCantidad: " + cantidad + " libras.\n";
        notifyObservers(mensaje);
    } else {
        System.out.println("El lote de " + varietal + " aún no cumple las 50 libras mínimas (" + cantidad + " libras registradas).");
    }
        
    }
}
