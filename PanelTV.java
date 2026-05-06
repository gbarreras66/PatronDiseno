package com.tvcontrol.panel;

import com.tvcontrol.dispositivo.DispositivoManipulacionTV;

/**
 * Implementación del panel físico del televisor.
 * Hereda directamente de DispositivoManipulacionTV ya que opera
 * con los botones físicos del TV, compatibles con la jerarquía existente.
 */
public class PanelTV extends DispositivoManipulacionTV {

    @Override
    public void encender() {
        System.out.println("[PanelTV] Presionando botón físico → Encender TV");
    }

    @Override
    public void apagar() {
        System.out.println("[PanelTV] Presionando botón físico → Apagar TV");
    }

    @Override
    public void manipularVolumen(int nivel) {
        System.out.println("[PanelTV] Presionando botón físico → Volumen: " + nivel);
    }

    @Override
    public void cambiarEntrada(String entrada) {
        System.out.println("[PanelTV] Presionando botón físico → Entrada: " + entrada);
    }
}
