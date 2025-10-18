package metier;

import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

public class CompteCourantServiceClient {

    public static CompteCourantService lookupRemote() {
        try {
            Properties props = new Properties();
            props.put(Context.INITIAL_CONTEXT_FACTORY, "org.jboss.naming.remote.client.InitialContextFactory");
            props.put(Context.PROVIDER_URL, "http-remoting://127.0.0.1:8080");
            props.put(Context.SECURITY_PRINCIPAL, "kaloina");
            props.put(Context.SECURITY_CREDENTIALS, "kaloina");
            props.put("jboss.naming.client.ejb.context", true);

            InitialContext context = new InitialContext(props);

            CompteCourantService service = (CompteCourantService) context.lookup(
                    "app1/CompteCourantServiceBean!metier.CompteCourantService"
            );

            return service;
        } catch (NamingException ne) {
            throw new RuntimeException("Impossible de trouver le CompteCourantService remote", ne);
        }
    }
}
