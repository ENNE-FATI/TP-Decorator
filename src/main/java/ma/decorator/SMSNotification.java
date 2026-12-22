package ma.decorator;

public class SMSNotification implements Notification {

    @Override
    public boolean envoyer(String message, String destinataire) {

        double valeur = Math.random();

        if (valeur < 0.05) {
            System.out.println(
                    "[SMS] Erreur: Opérateur télécom inaccessible"
            );
            return false;
        }

        System.out.println("[SMS] Destinataire : " + destinataire);
        System.out.println("[SMS] Message : " + message);

        return true;
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}