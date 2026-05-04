package contenedor;

import agente.Agente1;
import agente.Agente2;
import agente.Agente3;
import agente.Agente4;
import agente.Agente5;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;

/**
 * Contenedor principal JADE.
 *
 * ── ORDEN DE CREACIÓN ──────────────────────────────
 *   1° Agente5  →  2° Agente4  →  3° Agente3
 *   4° Agente2  →  5° Agente1
 *
 * ── ARQUITECTURA DE COMUNICACIÓN ───────────────────
 *
 *   SIMPLE (una sola vez):
 *     Agente1 ──► Agente2 ──► Agente3
 *
 *   CÍCLICA (indefinida):
 *     Agente4 ◄──► Agente2
 *     Agente5 ◄──► Agente2
 *
 * Punto de entrada: método main().
 */
public class Contenedor {

    AgentController agenteController;
    AgentContainer mainContainer;
    Object[] contenedor = new Object[1];

    public void iniciar() {
        jade.core.Runtime runtime = jade.core.Runtime.instance();
        runtime.setCloseVM(true);

        System.out.println("Runtime creado.");

        Profile profile = new ProfileImpl(null, 1099, null);
        mainContainer = runtime.createMainContainer(profile);

        System.out.println("Contenedor principal creado.");
        contenedor[0] = this;

        iniciarAgentes();
    }

    /**
     * Crea y arranca los 5 agentes en el orden requerido: 5 → 4 → 3 → 2 → 1.
     * El mensaje de presentación de cada agente se imprime dentro de su setup().
     */
    private void iniciarAgentes() {
        try {
            // 1° Agente5
            mainContainer.createNewAgent(
                    "Agente5", Agente5.class.getName(), null).start();

            // 2° Agente4
            mainContainer.createNewAgent(
                    "Agente4", Agente4.class.getName(), null).start();

            // 3° Agente3
            mainContainer.createNewAgent(
                    "Agente3", Agente3.class.getName(), null).start();

            // 4° Agente2
            mainContainer.createNewAgent(
                    "Agente2", Agente2.class.getName(), null).start();

            // 5° Agente1 — último en crearse, primero en comunicarse
            agenteController = mainContainer.createNewAgent(
                    "Agente1", Agente1.class.getName(), null);
            agenteController.start();

        } catch (StaleProxyException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Contenedor().iniciar();
    }
}
