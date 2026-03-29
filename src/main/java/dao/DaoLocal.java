package dao;

import org.springframework.stereotype.Component;

// Bean principal - source de données locale
@Component("daoLocal")
public class DaoLocal implements IDao {
    @Override
    public double getData() {
        return 150;
    }
}