import jakarta.persistence.*;
import java.util.List;

public class LibroDAO {
    private EntityManagerFactory emf;

    public LibroDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarLibro(Libro l) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(l);
        em.getTransaction().commit();
        em.close();
    }

    public void borrarLibro(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Libro l = em.find(Libro.class, id);
        if (l != null) em.remove(l);
        em.getTransaction().commit();
        em.close();
    }

    public Libro obtenerLibro(int id) {
        EntityManager em = emf.createEntityManager();
        Libro l = em.find(Libro.class, id);
        em.close();
        return l;
    }

    public List<Libro> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l", Libro.class);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerPorGenero(String genero) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.genero = :g", Libro.class);
        q.setParameter("g", genero);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerPocosEjemplares() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles < 3", Libro.class);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerPublicadosDesde2000() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.anyoPublicacion >= 2000", Libro.class);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerPorAutorContiene(String texto) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.autor LIKE :t", Libro.class);
        q.setParameter("t", "%" + texto + "%");
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerTop5Caros() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l ORDER BY l.precio DESC", Libro.class);
        q.setMaxResults(5);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public long obtenerNumLibrosDiferentes() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Long> q = em.createQuery("SELECT COUNT(l) FROM Libro l", Long.class);
        long res = q.getSingleResult();
        em.close();
        return res;
    }

    public Double obtenerPrecioMedio() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> q = em.createQuery("SELECT AVG(l.precio) FROM Libro l", Double.class);
        Double res = q.getSingleResult();
        em.close();
        return res;
    }

    public Libro obtenerMasAntiguo() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l ORDER BY l.anyoPublicacion ASC", Libro.class);
        q.setMaxResults(1);
        Libro res = q.getSingleResult();
        em.close();
        return res;
    }

    public List<Object[]> obtenerLibrosAgrupadosGenero() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> q = em.createQuery("SELECT l.genero, COUNT(l) FROM Libro l GROUP BY l.genero", Object[].class);
        List<Object[]> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Object[]> obtenerPrecioMedioPorGenero() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> q = em.createQuery("SELECT l.genero, AVG(l.precio) FROM Libro l GROUP BY l.genero", Object[].class);
        List<Object[]> res = q.getResultList();
        em.close();
        return res;
    }

    public List<String> obtenerGenerosMasDe100Ejemplares() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<String> q = em.createQuery("SELECT l.genero FROM Libro l GROUP BY l.genero HAVING SUM(l.ejemplaresDisponibles) > 100", String.class);
        List<String> res = q.getResultList();
        em.close();
        return res;
    }
}