package presentation;

import metier.IMetier;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;

public class Presentation2 {
    private static String[] loadClassNames(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String daoClassName = br.readLine();
            String metierClassName = br.readLine();
            if (daoClassName == null || metierClassName == null) {
                throw new IllegalArgumentException("Le fichier config.txt doit contenir 2 noms de classes.");
            }
            return new String[]{daoClassName.trim(), metierClassName.trim()};
        }
    }

    public static void main(String[] args) throws Exception {
        String[] classNames = loadClassNames("config.txt");

        Class<?> cDao = Class.forName(classNames[0]);
        Object dao = cDao.getDeclaredConstructor().newInstance();
        System.out.println("[CONTAINER] DAO instancié : " + classNames[0]);

        Class<?> cMetier = Class.forName(classNames[1]);
        Object metier = cMetier.getDeclaredConstructor().newInstance();
        System.out.println("[CONTAINER] Métier instancié : " + classNames[1]);

        Method setDao = metier.getClass().getMethod("setDao", dao.getClass().getInterfaces()[0]);
        setDao.invoke(metier, dao);

        double resultat = ((IMetier) metier).calcul();
        System.out.println("Résultats = " + resultat);
    }
}
