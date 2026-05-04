package agente;

import comunicacion.EnviarMensaje;
import jade.core.Agent;
import jade.core.behaviours.SimpleBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agente1 — 5° en crearse. Iniciador de la cadena simple.
 *
 * Tipo de comunicación: SIMPLE — envía UN mensaje a Agente2 y termina.
 * Es el primer eslabón de la cadena:
 *
 *   [Agente1] ──simple──► [Agente2] ──simple──► [Agente3]
 */
public class Agente1 extends Agent {

    @Override
    protected void setup() {
        System.out.println("==================================================");
        System.out.println("Hola, soy el Agente 1, comunicándome con el Agente2");
        System.out.println("==================================================");

        addBehaviour(new ComunicacionSimple());
    }

    @Override
    protected void takeDown() {
        System.out.println("[Agente1] Finalizando — comunicación simple completada.");
    }

    /**
     * Comportamiento SIMPLE: envía UN único mensaje a Agente2
     * y termina su ejecución. No espera respuesta.
     */
    class ComunicacionSimple extends SimpleBehaviour {

        private boolean terminado = false;

        @Override
        public void action() {
            System.out.println("[Agente1] ► [SIMPLE] Enviando mensaje a Agente2...");

            EnviarMensaje.enviarMensajeString(
                    ACLMessage.INFORM,
                    "Agente2",
                    getAgent(),
                    "Hola Agente2, soy " + getLocalName() + ". Inicio la cadena simple.",
                    "simple-1-2"
            );

            System.out.println("[Agente1] ► [SIMPLE] Mensaje enviado. Cadena 1 → 2 → 3 iniciada.");
            terminado = true;
        }

        @Override
        public boolean done() {
            return terminado;
        }
    }
}
