package agente;

import comunicacion.EnviarMensaje;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.SimpleBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agente2 — 4° en crearse. Hub central con dos tipos de comportamiento.
 *
 * COMUNICACIÓN SIMPLE  (1 sola vez):
 *   [Agente1] ──► [Agente2] ──► [Agente3]
 *
 * COMUNICACIÓN CÍCLICA (indefinida):
 *   [Agente2] ←──► [Agente4]
 *   [Agente2] ←──► [Agente5]
 *
 * Al iniciarse agrega ambos behaviours: primero atiende
 * la cadena simple (1→2→3), luego entra en el ciclo con 4 y 5.
 */
public class Agente2 extends Agent {

    @Override
    protected void setup() {
        System.out.println("==================================================");
        System.out.println("Hola, soy el Agente 2, comunicándome con el Agente3, Agente4 y Agente5");
        System.out.println("==================================================");

        // Primero: comportamiento SIMPLE para la cadena 1→2→3
        addBehaviour(new RecibirDeAgente1());

        // Segundo: comportamiento CÍCLICO para responder a Agente4 y Agente5
        addBehaviour(new ResponderCiclico());
    }

    @Override
    protected void takeDown() {
        System.out.println("[Agente2] Hub finalizando.");
    }

    // =========================================================
    // COMPORTAMIENTO SIMPLE — cadena 1 → 2 → 3
    // =========================================================

    /**
     * Recibe UN mensaje de Agente1 (SimpleBehaviour),
     * lo imprime y reenvía a Agente3. Se ejecuta una sola vez.
     */
    class RecibirDeAgente1 extends SimpleBehaviour {

        private boolean terminado = false;

        @Override
        public void action() {
            // Esperar mensaje de Agente1 con conversationID específico
            ACLMessage mensaje = blockingReceive(
                    jade.lang.acl.MessageTemplate.MatchConversationId("simple-1-2")
            );

            if (mensaje != null) {
                System.out.println("[Agente2] ◄ [SIMPLE] Recibido de "
                        + mensaje.getSender().getLocalName()
                        + ": " + mensaje.getContent());

                // Reenviar a Agente3 (cadena simple)
                EnviarMensaje.enviarMensajeString(
                        ACLMessage.INFORM,
                        "Agente3",
                        getAgent(),
                        "Agente2 reenvía a Agente3 → original de "
                                + mensaje.getSender().getLocalName()
                                + ": " + mensaje.getContent(),
                        "simple-2-3"
                );
                System.out.println("[Agente2] ► [SIMPLE] Reenviado a Agente3");

                terminado = true;
            }
        }

        @Override
        public boolean done() {
            return terminado;
        }
    }

    // =========================================================
    // COMPORTAMIENTO CÍCLICO — responde a Agente4 y Agente5
    // =========================================================

    /**
     * Escucha mensajes de Agente4 y Agente5 indefinidamente (CyclicBehaviour)
     * y responde a cada uno confirmando la recepción.
     */
    class ResponderCiclico extends CyclicBehaviour {

        // --- NUEVA DIRECTRIZ: CONTADOR DE MENSAJES ---
        private int contador = 0;

        @Override
        public void action() {
            // --- NUEVA DIRECTRIZ: RESTRICCIÓN A 3 MENSAJES ---
            if (contador >= 15) {
                System.out.println("[Agente2] Restricción de 3 mensajes alcanzada. Terminando comunicación cíclica.");
                myAgent.doDelete();
                return;
            }

            // Escuchar mensajes cíclicos de Agente4 o Agente5
            ACLMessage mensaje = blockingReceive(
                    jade.lang.acl.MessageTemplate.or(
                            jade.lang.acl.MessageTemplate.MatchConversationId("ciclico-4-2"),
                            jade.lang.acl.MessageTemplate.MatchConversationId("ciclico-5-2")
                    )
            );

            if (mensaje != null) {
                String emisor = mensaje.getSender().getLocalName();
                System.out.println("[Agente2] ◄ [CÍCLICO] Recibido de "
                        + emisor + ": " + mensaje.getContent());

                // Responder al emisor para mantener el ciclo
                EnviarMensaje.enviarMensajeString(
                        ACLMessage.INFORM,
                        emisor,
                        getAgent(),
                        "Hola " + emisor + ", soy Agente2 — recibí tu mensaje correctamente.",
                        mensaje.getConversationId()
                );
                System.out.println("[Agente2] ► [CÍCLICO] Respuesta enviada a " + emisor);

                // --- NUEVA DIRECTRIZ: INCREMENTO DEL CONTADOR ---
                contador++;
            }
        }
    }
}