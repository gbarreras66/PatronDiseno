package com.tvcontrol.smartphone;

/**
 * Clase SmartPhone: dispositivo con capacidades WiFi para controlar el TV.
 *
 * IMPORTANTE: Esta clase NO hereda de DispositivoManipulacionTV porque sus
 * métodos, aunque logran el mismo fin, siguen una secuencia de pasos
 * completamente diferente (conexión WiFi, escaneo de red, selección, etc.).
 *
 * En el patrón Adapter, esta clase es el "Adaptee" (el componente
 * incompatible que necesita ser adaptado).
 */
public class SmartPhone {

    private final String modelo;

    public SmartPhone(String modelo) {
        this.modelo = modelo;
    }

    // ---------------------------------------------------------------
    // Métodos propios del SmartPhone (interfaz incompatible)
    // ---------------------------------------------------------------

    /**
     * Abre la aplicación de control en el SmartPhone.
     */
    public void iniciarAplicacion() {
        System.out.println("  [SmartPhone - " + modelo + "] Iniciando aplicación de control...");
    }

    /**
     * Escanea la red WiFi en busca de televisores disponibles.
     */
    public void escanearDispositivosEnLaRed() {
        System.out.println("  [SmartPhone - " + modelo + "] Escaneando dispositivos en la red WiFi...");
    }

    /**
     * Selecciona el televisor objetivo dentro de la red.
     */
    public void seleccionarDispositivo() {
        System.out.println("  [SmartPhone - " + modelo + "] Seleccionando TV en la red...");
    }

    /**
     * Envía la orden de encender al TV seleccionado.
     */
    public void iniciarDispositivo() {
        System.out.println("  [SmartPhone - " + modelo + "] Enviando comando → ENCENDER TV");
    }

    /**
     * Envía la orden de apagar al TV seleccionado.
     */
    public void detenerDispositivo() {
        System.out.println("  [SmartPhone - " + modelo + "] Enviando comando → APAGAR TV");
    }

    /**
     * Envía la orden de cambiar volumen al TV seleccionado.
     *
     * @param nivel nivel de volumen deseado
     */
    public void manipularVolumen(int nivel) {
        System.out.println("  [SmartPhone - " + modelo + "] Enviando comando → VOLUMEN: " + nivel);
    }

    /**
     * Envía la orden de cambiar entrada al TV seleccionado.
     *
     * @param entrada entrada destino (HDMI1, HDMI2, etc.)
     */
    public void cambiarEntrada(String entrada) {
        System.out.println("  [SmartPhone - " + modelo + "] Enviando comando → ENTRADA: " + entrada);
    }
}
