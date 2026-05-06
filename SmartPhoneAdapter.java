package com.tvcontrol.adapter;

import com.tvcontrol.dispositivo.DispositivoManipulacionTV;
import com.tvcontrol.smartphone.SmartPhone;

/**
 * ============================================================
 *  PATRÓN DE DISEÑO APLICADO: ADAPTER (Adaptador de objetos)
 * ============================================================
 *
 * PROBLEMA:
 *   SmartPhone puede controlar el TV pero su interfaz es incompatible
 *   con DispositivoManipulacionTV. No puede heredar directamente porque
 *   cada operación requiere una secuencia de pasos WiFi propia.
 *
 * SOLUCIÓN — Patrón Adapter:
 *   SmartPhoneAdapter actúa como un "traductor" entre las dos interfaces:
 *   - Hereda de DispositivoManipulacionTV  → el sistema existente lo acepta
 *   - Contiene un SmartPhone (composición) → delega en él la lógica real
 *
 * ROLES EN EL PATRÓN:
 *   - Target   → DispositivoManipulacionTV  (interfaz que el sistema espera)
 *   - Adaptee  → SmartPhone                 (clase incompatible a adaptar)
 *   - Adapter  → SmartPhoneAdapter          (esta clase — hace la traducción)
 *   - Client   → Main                       (usa DispositivoManipulacionTV)
 *
 * BENEFICIOS:
 *   ✔ No se modifica SmartPhone ni ninguna clase existente.
 *   ✔ El resto del sistema no sabe que está usando un SmartPhone.
 *   ✔ Principio Abierto/Cerrado: el sistema está abierto a extensión
 *     pero cerrado a modificación.
 *
 *  Secuencias traducidas:
 *  ┌─────────────────────┬──────────────────────────────────────────────────────────┐
 *  │ encender()          │ iniciarAplicacion → escanear → seleccionar → iniciar     │
 *  │ apagar()            │ iniciarAplicacion → escanear → seleccionar → detener     │
 *  │ manipularVolumen()  │ iniciarAplicacion → escanear → seleccionar → volumen     │
 *  │ cambiarEntrada()    │ iniciarAplicacion → escanear → seleccionar → entrada     │
 *  └─────────────────────┴──────────────────────────────────────────────────────────┘
 */
public class SmartPhoneAdapter extends DispositivoManipulacionTV {

    /** El SmartPhone real que será adaptado. */
    private final SmartPhone smartPhone;

    /**
     * Constructor que recibe el SmartPhone a adaptar.
     *
     * @param smartPhone instancia del SmartPhone que realizará las operaciones
     */
    public SmartPhoneAdapter(SmartPhone smartPhone) {
        this.smartPhone = smartPhone;
    }

    /**
     * Traduce encender() a la secuencia WiFi correspondiente:
     * iniciarAplicacion → escanear → seleccionar → iniciarDispositivo
     */
    @Override
    public void encender() {
        System.out.println("[SmartPhoneAdapter] Traduciendo encender() →");
        smartPhone.iniciarAplicacion();
        smartPhone.escanearDispositivosEnLaRed();
        smartPhone.seleccionarDispositivo();
        smartPhone.iniciarDispositivo();
    }

    /**
     * Traduce apagar() a la secuencia WiFi correspondiente:
     * iniciarAplicacion → escanear → seleccionar → detenerDispositivo
     */
    @Override
    public void apagar() {
        System.out.println("[SmartPhoneAdapter] Traduciendo apagar() →");
        smartPhone.iniciarAplicacion();
        smartPhone.escanearDispositivosEnLaRed();
        smartPhone.seleccionarDispositivo();
        smartPhone.detenerDispositivo();
    }

    /**
     * Traduce manipularVolumen() a la secuencia WiFi correspondiente:
     * iniciarAplicacion → escanear → seleccionar → manipularVolumen
     *
     * @param nivel nivel de volumen deseado
     */
    @Override
    public void manipularVolumen(int nivel) {
        System.out.println("[SmartPhoneAdapter] Traduciendo manipularVolumen(" + nivel + ") →");
        smartPhone.iniciarAplicacion();
        smartPhone.escanearDispositivosEnLaRed();
        smartPhone.seleccionarDispositivo();
        smartPhone.manipularVolumen(nivel);
    }

    /**
     * Traduce cambiarEntrada() a la secuencia WiFi correspondiente:
     * iniciarAplicacion → escanear → seleccionar → cambiarEntrada
     *
     * @param entrada entrada destino (HDMI1, HDMI2, TV, etc.)
     */
    @Override
    public void cambiarEntrada(String entrada) {
        System.out.println("[SmartPhoneAdapter] Traduciendo cambiarEntrada(" + entrada + ") →");
        smartPhone.iniciarAplicacion();
        smartPhone.escanearDispositivosEnLaRed();
        smartPhone.seleccionarDispositivo();
        smartPhone.cambiarEntrada(entrada);
    }
}
