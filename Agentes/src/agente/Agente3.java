package agente;

import jade.core.Agent;
import jade.core.behaviours.SimpleBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agente3 — 3° en crearse.
 *
 * Tipo de comunicación: SIMPLE — recibe UN mensaje de Agente2 y termina.
 * Es el receptor final de la cadena simple:
 *
 *   [Agente1] ──simple──► [Agente2] ──simple──► [Agente3]
 */
public class Agente3 extends Agent {

    @Override
    protected void setup() {
        System.out.println("==================================================");
        System.out.println("Hola, soy el Agente 3, comunicándome con el Agente2");
        System.out.println("==================================================");

        addBehaviour(new ComunicacionSimple());
    }

    @Override
    protected void takeDown() {
        System.out.println("[Agente3] Finalizando — comunicación simple completada.");
    }

    /**
     * Comportamiento SIMPLE: espera UN único mensaje de Agente2,
     * lo muestra en consola y termina su ejecución.
     */
    class ComunicacionSimple extends SimpleBehaviour {

        private boolean terminado = false;

        @Override
        public void action() {
            // Esperar el mensaje de Agente2
            ACLMessage mensaje = blockingReceive();

            if (mensaje != null) {
                System.out.println("\n==================================================");
                System.out.println("[Agente3] ◄ Mensaje recibido de: "
                        + mensaje.getSender().getLocalName());
                System.out.println("           Contenido: " + mensaje.getContent());
                System.out.println("           Cadena simple completada: 1 → 2 → 3  ✓");
                System.out.println("==================================================\n");

                terminado = true;
            }
        }

        @Override
        public boolean done() {
            return terminado;
        }
    }
}
