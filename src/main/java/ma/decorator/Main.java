package ma.decorator;

public class Main {

    public static void main(String[] args) {

        Notification email = new EmailNotification();

        Chiffreur chiffreur = new Base64Chiffreur();


        Notification notificationChiffree = new ChiffrementDecorator(email, chiffreur);

        Notification notificationFinale = new RetryDecorator(notificationChiffree, 5);

        System.out.println("\n Canal : " + notificationFinale.getCanal());

        notificationFinale.envoyer(
                "Bonjour, votre compte est active.",
                "client@gmail.com"
        );
    }
}