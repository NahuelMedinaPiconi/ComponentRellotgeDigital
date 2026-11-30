package medina_piconi_nahuel_dl03_tasca.component;

import java.util.EventListener;
import medina_piconi_nahuel_dl03_tasca.dto.AlarmaEvent;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gerre
 */
public interface AlarmaListener extends EventListener {

    void alarmaActivada(AlarmaEvent event);
}
