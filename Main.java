package com.tvcontrol.main;

import com.tvcontrol.adapter.SmartPhoneAdapter;
import com.tvcontrol.dispositivo.DispositivoManipulacionTV;
import com.tvcontrol.infrarrojo.ControlInfrarrojo;
import com.tvcontrol.panel.PanelTV;
import com.tvcontrol.smartphone.SmartPhone;

/**
 * Clase principal que demuestra el funcionamiento del sistema
 * con el patrón Adapter aplicado.
 *
 * El método usarDispositivo() solo conoce DispositivoManipulacionTV.
 * No sabe si está usando un control infrarrojo, el panel físico
 * o un SmartPhone adaptado — eso es el poder del patrón Adapter.
 */
public class Main {

    /**
     * Simula el uso completo de cualquier dispositivo de control del TV.
     * Este método representa al "Client" en el patrón Adapter: trabaja
     * únicamente con la abstracción DispositivoManipulacionTV.
     *
     * @param dispositivo cualquier implementación de DispositivoManipulacionTV
     * @param nombre      nombre descriptivo del dispositivo para la consola
     */
    public static void usarDispositivo(DispositivoManipulacionTV dispositivo, String nombre) {
        System.out.println("=".repeat(60));
        System.out.println("  Usando: " + nombre);
        System.out.println("=".repeat(60));
        dispositivo.encender();
        System.out.println();
        dispositivo.manipularVolumen(25);
        System.out.println();
        dispositivo.cambiarEntrada("HDMI1");
        System.out.println();
        dispositivo.apagar();
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       SISTEMA DE CONTROL DE TV — Patrón Adapter          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        // -----------------------------------------------------------
        // 1. Control Infrarrojo — herencia directa (sin cambios)
        // -----------------------------------------------------------
        DispositivoManipulacionTV controlIR = new ControlInfrarrojo();
        usarDispositivo(controlIR, "Control Infrarrojo");

        // -----------------------------------------------------------
        // 2. Panel físico del TV — herencia directa (sin cambios)
        // -----------------------------------------------------------
        DispositivoManipulacionTV panelTV = new PanelTV();
        usarDispositivo(panelTV, "Panel Físico del TV");

        // -----------------------------------------------------------
        // 3. SmartPhone via Adapter — PATRÓN ADAPTER
        //    El sistema no sabe que por dentro es un SmartPhone.
        //    SmartPhoneAdapter traduce cada llamada a la secuencia WiFi.
        // -----------------------------------------------------------
        SmartPhone miCelular = new SmartPhone("Samsung Galaxy S24");
        DispositivoManipulacionTV adaptador = new SmartPhoneAdapter(miCelular);
        usarDispositivo(adaptador, "SmartPhone (vía Adapter)");

        // -----------------------------------------------------------
        // 4. Demostración polimórfica — el sistema trata a los tres
        //    dispositivos de forma idéntica gracias al Adapter.
        // -----------------------------------------------------------
        System.out.println("=".repeat(60));
        System.out.println("  Demo polimórfica — array de dispositivos");
        System.out.println("=".repeat(60));

        DispositivoManipulacionTV[] dispositivos = {
            new ControlInfrarrojo(),
            new PanelTV(),
            new SmartPhoneAdapter(new SmartPhone("iPhone 15"))
        };

        for (DispositivoManipulacionTV d : dispositivos) {
            d.encender();
            d.apagar();
            System.out.println("---");
        }

        System.out.println();
        System.out.println("✔ Todos los dispositivos operaron a través de la misma");
        System.out.println("  interfaz DispositivoManipulacionTV sin modificar");
        System.out.println("  ninguna clase existente.");
        System.out.println();
    }
}
