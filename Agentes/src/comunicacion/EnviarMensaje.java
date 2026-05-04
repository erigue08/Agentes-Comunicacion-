package comunicacion;

import jade.core.AID;
import jade.core.Agent;
import jade.domain.FIPANames;
import jade.lang.acl.ACLMessage;

import java.io.IOException;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase utilitaria para el envío de mensajes ACL entre agentes JADE.
 * Centraliza la lógica de construcción de mensajes para mantener
 * los agentes limpios y desacoplados del protocolo de mensajería.
 *
 * Métodos disponibles:
 *  - enviarMensajeString  → contenido en texto plano
 *  - enviarMensajeObject  → contenido como objeto serializable
 */
public class EnviarMensaje {

    /**
     * Envía un mensaje ACL con contenido en texto (String).
     *
     * @param tipoMsj        Tipo FIPA: ACLMessage.INFORM, REQUEST, etc.
     * @param receptor       Nickname (localName) del agente destino
     * @param agenteEmisor   Referencia al agente que envía
     * @param contenido      Texto del mensaje
     * @param conversationID Identificador de la conversación
     */
    public static void enviarMensajeString(int tipoMsj, String receptor,
            Agent agenteEmisor, String contenido, String conversationID) {

        ACLMessage acl = new ACLMessage(tipoMsj);
        AID id = new AID();
        id.setLocalName(receptor);
        acl.addReceiver(id);
        acl.setSender(agenteEmisor.getAID());
        acl.setLanguage(FIPANames.ContentLanguage.FIPA_SL);
        acl.setContent(contenido);
        acl.setConversationId(conversationID);
        agenteEmisor.send(acl);
    }

    /**
     * Envía un mensaje ACL con contenido como objeto serializable.
     *
     * @param tipoMsj        Tipo FIPA: ACLMessage.INFORM, REQUEST, etc.
     * @param receptor       Nickname (localName) del agente destino
     * @param agenteEmisor   Referencia al agente que envía
     * @param contenido      Objeto serializable a enviar
     * @param conversationID Identificador de la conversación
     */
    public static void enviarMensajeObject(int tipoMsj, String receptor,
            Agent agenteEmisor, Serializable contenido, String conversationID) {

        ACLMessage acl = new ACLMessage(tipoMsj);
        AID id = new AID();
        id.setLocalName(receptor);
        acl.addReceiver(id);
        acl.setSender(agenteEmisor.getAID());
        acl.setLanguage(FIPANames.ContentLanguage.FIPA_SL);
        try {
            acl.setContentObject(contenido);
        } catch (IOException ex) {
            Logger.getLogger(EnviarMensaje.class.getName())
                  .log(Level.SEVERE, "Error serializando contenido", ex);
        }
        acl.setConversationId(conversationID);
        agenteEmisor.send(acl);
    }
}
