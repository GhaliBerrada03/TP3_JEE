package dao;

import org.springframework.stereotype.Component;

// Bean alternatif - source de données secondaire
@Component("daoAlt")
public class DaoAlternatif implements IDao {
    @Override
    public double getData() {
        return 100;
    }
}