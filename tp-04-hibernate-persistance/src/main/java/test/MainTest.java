package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;

public class MainTest {
    public static void main(String[] args) {
        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        Salle salleA = new Salle("S1", "Salle Informatique");
        salleService.create(salleA);

        Machine m1 = new Machine("M-101", "Dell", salleA);
        machineService.create(m1);

        System.out.println("Données insérées avec succès !");
        System.out.println("Machines Dell : " + machineService.findByMarque("Dell").size());
    }
}
