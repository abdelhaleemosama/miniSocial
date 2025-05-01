package App;

import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

public class EMProducer {
	@Produces
    @PersistenceContext(unitName= "ItemPU")
    private EntityManager em;
}
