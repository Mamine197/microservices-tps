package metier;

import dao.IDao;

public class MetierImpl implements IMetier {
    private IDao dao;

    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        if (dao == null) {
            throw new IllegalStateException("Dépendance IDao non injectée dans MetierImpl.");
        }
        double resultat = dao.getValue() * 2;
        System.out.println("[METIER] Calcul effectué. Résultat : " + resultat);
        return resultat;
    }
}
