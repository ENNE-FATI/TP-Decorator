package ma.decorator;


public class ChiffrementDecorator extends NotificationDecorator {

    private Chiffreur chiffreur;

    public ChiffrementDecorator(Notification notification, Chiffreur chiffreur) {

        super(notification);
        this.chiffreur = chiffreur;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {

        String messageChiffre = chiffreur.chiffrer(message);

        System.out.println("[CHIFFREMENT] Message chiffre : " + messageChiffre);

        return notification.envoyer(messageChiffre, destinataire);
    }
}