package castellet.dam.m12.uf2.hibernate;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Controller {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Esport.class)
                .addAnnotatedClass(Atleta.class)
                .buildSessionFactory();

        Scanner scanner = new Scanner(System.in);

        int opcio = -1;

        while (opcio != 0) {

            System.out.println("\n1. Afegir esport");
            System.out.println("2. Afegir atleta");
            System.out.println("3. Llistar atletes per esport");
            System.out.println("4. Modificar atleta");
            System.out.println("0. Sortir");

            opcio = scanner.nextInt();
            scanner.nextLine();

            switch (opcio) {

                case 1: //Afegir esport
                    System.out.print("Nom de l'esport: ");
                    String nomEsport = scanner.nextLine();
                    Esport esport = new Esport(nomEsport);

                    Session session1 = sessionFactory.openSession();
                    Transaction tx1 = session1.beginTransaction();

                    session1.persist(esport);
                    tx1.commit();
                    session1.close();
                    break;


                case 2: //Afegir atleta
                    System.out.print("Nom de l'atleta: ");
                    String nomAtleta = scanner.nextLine();

                    System.out.print("Id de l'esport: ");
                    int idEsport = scanner.nextInt();
                    scanner.nextLine();

                    Session session2 = sessionFactory.openSession();
                    Transaction tx2 = session2.beginTransaction();

                    Esport esportAtleta = session2.find(Esport.class, idEsport);
                    Atleta atleta = new Atleta(nomAtleta, esportAtleta);
                    session2.persist(atleta);
                    tx2.commit();
                    session2.close();
                    break;


                case 3: //Llistar atletes per esport
                    System.out.print("Id de l'esport: ");
                    int idEsportList = scanner.nextInt();
                    scanner.nextLine();

                    Session session3 = sessionFactory.openSession();
                    List<Atleta> atletes = session3
                            .createQuery("FROM Atleta WHERE deporte.cod = :id", Atleta.class)
                            .setParameter("id", idEsportList)
                            .getResultList();

                    for (Atleta a : atletes) {
                        System.out.println(a.getCod() + " - " + a.getNombre());
                    }
                    session3.close();
                    break;


                case 4: //Modificar atleta
                    System.out.print("Introdueix l'Id de l'atleta a modificar: ");
                    int idAtleta = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nou nom de l'atleta: ");
                    String nouNom = scanner.nextLine();

                    Session session4 = sessionFactory.openSession();
                    Transaction tx4 = session4.beginTransaction();

                    Atleta atletaMod = session4.find(Atleta.class, idAtleta);
                    if (atletaMod != null) {
                        atletaMod.setNombre(nouNom);
                        session4.merge(atletaMod);
                    }
                    tx4.commit();
                    session4.close();
                    break;


                case 0:
                    System.out.println("Adéu");
                    break;
            }
        }

        scanner.close();
        sessionFactory.close();
    }
}