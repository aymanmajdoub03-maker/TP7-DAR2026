package jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {
    public static void main(String[] args) {
        try {
            // 4. Initialiser la ConnectionFactory vers localhost:61616
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("tcp://localhost:61616");

            // 5. Créer la Connection
            Connection connection = connectionFactory.createConnection();

            // 6. Créer la Session (non transactionnelle côté consommateur)
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // 7. Créer la destination de type Topic (même nom que le producteur)
            Destination destination = session.createTopic("DTopic");

            // 8. Créer le MessageConsumer associé à la session et au Topic
            MessageConsumer consumer = session.createConsumer(destination);

            // 9. Démarrer la connexion pour autoriser la réception
            connection.start();

            // 10. Mettre en place le JMS Listener pour la réception asynchrone
            consumer.setMessageListener(new MessageListener() {
                @Override
                public void onMessage(Message message) {
                    try {
                        if (message instanceof TextMessage) {
                            TextMessage textMessage = (TextMessage) message;
                            System.out.println("Received: " + textMessage.getText());
                        } else {
                            System.out.println("Received: " + message);
                        }
                    } catch (JMSException e) {
                        e.printStackTrace();
                    }
                }
            });

            System.out.println("JMSConsumer en attente de messages sur DTopic...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}