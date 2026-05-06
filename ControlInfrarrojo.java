package com.tvcontrol.infrarrojo;

import com.tvcontrol.dispositivo.DispositivoManipulacionTV;

/**
 * Implementación del control remoto por infrarrojo.
 * Hereda directamente de DispositivoManipulacionTV ya que su
 * mecanismo de comunicación es compatible con la jerarquía existente.
 */
public class ControlInfrarrojo extends DispositivoManipulacionTV {

    @Override
    public void encender() {
        System.out.println("[ControlInfrarrojo] Enviando señal IR → Encender TV");
    }

    @Override
    public void apagar() {
        System.out.println("[ControlInfrarrojo] Enviando señal IR → Apagar TV");
    }

    @Override
    public void manipularVolumen(int nivel) {
        System.out.println("[ControlInfrarrojo] Enviando señal IR → Volumen: " + nivel);
    }

    @Override
    public void cambiarEntrada(String entrada) {
        System.out.println("[ControlInfrarrojo] Enviando señal IR → Entrada: " + entrada);
    }
}
