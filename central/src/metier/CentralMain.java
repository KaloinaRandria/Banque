package metier;

public class CentralMain {
    public static void main(String[] args) {
        CompteCourantService ccService = CompteCourantServiceClient.lookupRemote();

        System.out.println("Solde CC001 = " + ccService.getSolde("CC001"));
        System.out.println("Solde CC002 = " + ccService.getSolde("CC002"));
        ccService.deposer("CC001", 200);
        System.out.println("Après dépôt, solde CC001 = " + ccService.getSolde("CC001"));
        ccService.retirer("CC001", 50);
        System.out.println("Après retrait, solde CC001 = " + ccService.getSolde("CC001"));
    }
}
