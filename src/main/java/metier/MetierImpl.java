package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("service")
public class MetierImpl implements IMetier {

    @Autowired
    @Qualifier("daoLocal")  // Changer par "daoAlt" pour obtenir 226.5
    private IDao dao;

    @Override
    public double compute() {
        return dao.getData() * 2;
    }
}