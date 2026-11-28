package jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.Destination;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {
    public static void main(String[] args) {
        try {
            // 2, 3, 4. Créer et configurer la ConnectionFactory avec l'URL TCP du broker
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("tcp://localhost:61616");

            // 5. Créer et démarrer la Connection
            Connection connection = connectionFactory.createConnection();
            connection.start();

            // 6. Créer une Session transactionnelle (true) avec AUTO_ACKNOWLEDGE
            Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

            // 7. Créer un objet Topic comme destination
            Destination destination = session.createTopic("DTopic");

            // 8. Créer le MessageProducer et définir le mode NON_PERSISTENT
            MessageProducer producer = session.createProducer(destination);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            // 9. Créer le TextMessage et l'envoyer
            String text = "Hello World! From: Majdoub Ayman";
            TextMessage message = session.createTextMessage(text);
            producer.send(message);

            // Valider la transaction (obligatoire car session transactionnelle = true)
            session.commit();
            System.out.println("Message envoyé : " + text);

            // 10 & 11. Fermer la session et la connexion
            session.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}