package agente;

import comunicacion.EnviarMensaje;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agente5 — 1° en crearse.
 *
 * Tipo de comunicación: CÍCLICA con Agente2.
 * Envía un mensaje a Agente2 y espera respuesta indefinidamente,
 * repitiendo el ciclo cada vez que recibe una contestación.
 *
 *   [Agente5] ←──CÍCLICO──► [Agente2]
 */
public class Agente5 extends Agent {

    @Override
    protected void setup() {
        System.out.println("==================================================");
        System.out.println("Hola, soy el Agente 5, comunicándome con el Agente2");
        System.out.println("==================================================");

        addBehaviour(new ComunicacionCiclica());
    }

    @Override
    protected void takeDown() {
        System.out.println("[Agente5] Finalizando.");
    }

    /**
     * Comportamiento CÍCLICO: envía un saludo a Agente2
     * y espera su respuesta en cada iteración del ciclo.
     */
    class ComunicacionCiclica extends CyclicBehaviour {

        private int ciclo = 0;

        @Override
        public void action() {
            ciclo++;

            // --- Enviar mensaje a Agente2 ---
            EnviarMensaje.enviarMensajeString(
                    ACLMessage.INFORM,
                    "Agente2",
                    getAgent(),
                    "Hola Agente2, soy " + getLocalName() + " - ciclo #" + ciclo,
                    "ciclico-5-2"
            );
            System.out.println("[Agente5] ► Ciclo #" + ciclo + " — mensaje enviado a Agente2");

            // --- Esperar respuesta de Agente2 ---
            ACLMessage respuesta = blockingReceive();
            if (respuesta != null) {
                System.out.println("[Agente5] ◄ Respuesta de "
                        + respuesta.getSender().getLocalName()
                        + ": " + respuesta.getContent());
            }
        }
    }
}
