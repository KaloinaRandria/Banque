package metier;

import javax.ejb.Remote;

@Remote
public interface CompteCourantService {
    double getSolde(String numeroCompte);
    void deposer(String numeroCompte, double montant);
    void retirer(String numeroCompte, double montant);
}
