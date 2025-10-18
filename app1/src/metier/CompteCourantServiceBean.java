package metier;

import javax.ejb.Stateless;
import javax.ejb.Stateful;
import java.util.HashMap;
import java.util.Map;

@Stateless
public class CompteCourantServiceBean implements CompteCourantService {

    private static Map<String, Double> comptes = new HashMap<>();

    static {
        comptes.put("CC001", 1000.0);
        comptes.put("CC002", 500.0);
    }

    @Override
    public double getSolde(String numeroCompte) {
        return comptes.getOrDefault(numeroCompte, 0.0);
    }

    @Override
    public void deposer(String numeroCompte, double montant) {
        comptes.put(numeroCompte, getSolde(numeroCompte) + montant);
    }

    @Override
    public void retirer(String numeroCompte, double montant) {
        comptes.put(numeroCompte, getSolde(numeroCompte) - montant);
    }
}
