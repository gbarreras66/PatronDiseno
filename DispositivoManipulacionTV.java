package com.tvcontrol.dispositivo;

/**
 * Clase abstracta que define el contrato base para todos los dispositivos
 * que pueden manipular un televisor.
 *
 * Patrón aplicado: esta clase actúa como el "Target" en el patrón Adapter,
 * definiendo la interfaz que el resto del sistema espera.
 */
public abstract class DispositivoManipulacionTV {

    /**
     * Enciende el televisor.
     */
    public abstract void encender();

    /**
     * Apaga el televisor.
     */
    public abstract void apagar();

    /**
     * Manipula el volumen del televisor.
     *
     * @param nivel nivel de volumen deseado (ej: 1-100)
     */
    public abstract void manipularVolumen(int nivel);

    /**
     * Cambia la entrada del televisor (HDMI1, HDMI2, TV, etc.).
     *
     * @param entrada nombre de la entrada a seleccionar
     */
    public abstract void cambiarEntrada(String entrada);
}
