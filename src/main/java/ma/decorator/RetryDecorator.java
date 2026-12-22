package ma.decorator;

public class RetryDecorator extends NotificationDecorator {

    private int maxTentatives;

    public RetryDecorator(Notification notification, int maxTentatives) {
        super(notification);
        this.maxTentatives = maxTentatives;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {

        System.out.println("[RETRY] Nombre maximum de tentatives : " + maxTentatives);

        for (int i = 1; i <= maxTentatives; i++) {

            System.out.println("[RETRY] Tentative " + i);

            boolean resultat = notification.envoyer(
                    message, destinataire
            );

            if (resultat) {
                System.out.println("[RETRY] Envoi réussi !");
                return true;
            }
        }

        System.out.println("[RETRY] Échec définitif après " + maxTentatives + " tentatives.");

        return false;
    }
}