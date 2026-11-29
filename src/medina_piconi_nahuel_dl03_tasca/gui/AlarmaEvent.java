package medina_piconi_nahuel_dl03_tasca.gui;

import java.util.EventObject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gerre
 */
public class AlarmaEvent extends EventObject {

    private static final long serialVersionUID = 1L;

    private final String missatge;
    private final int hora;
    private final int minut;

    public AlarmaEvent(Object source, String missatge, int hora, int minut) {
        super(source);
        this.missatge = missatge;
        this.hora = hora;
        this.minut = minut;
    }

    public String getMissatge() {
        return missatge;
    }

    public int getHora() {
        return hora;
    }

    public int getMinut() {
        return minut;
    }
}
