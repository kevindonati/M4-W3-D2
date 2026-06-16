package kevindonati;

import DAO.EventoDAO;
import exceptions.NotFoundExceptions;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import kevindonati.entities.Evento;
import kevindonati.entities.EventoType;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("gestioneeventi");

    public static void main(String[] args) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EventoDAO eventoDAO = new EventoDAO(entityManager);

        Evento ev1 = new Evento("Concerto", LocalDate.of(2027, 4, 6), "Concerto Marracash Sansiro", EventoType.PUBBLICO, 200000);
        Evento ev2 = new Evento("Mercato usato", LocalDate.of(2026, 8, 6), "Mercatino dell'usato Genova Piazza Principe", EventoType.PUBBLICO, 120000);
        Evento ev3 = new Evento("Party yacht Monaco", LocalDate.of(2026, 8, 15), "Luxury party sullo yacht a Monaco", EventoType.PRIVATO, 300);

        // eventoDAO.save(ev1);
        // eventoDAO.save(ev2);
        // eventoDAO.save(ev3);

        try {
            Evento ricerca = eventoDAO.getById(2);
            System.out.println(ricerca);
        } catch (NotFoundExceptions ex) {
            System.out.println(ex.getMessage());
        }

        try {
            eventoDAO.delete(1);
        } catch (NotFoundExceptions ex) {
            System.out.println(ex.getMessage());
        }
    }
}
