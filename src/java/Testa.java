
import java.time.LocalDate;
import javax.persistence.EntityManagerFactory;
import javax.persistence.*;


public class Testa {
    public static void main (String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TechInventoryPU");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        Dispositivo dispositivo = new Dispositivo();
        
        dispositivo.setDataAquisicao(LocalDate.now());
        dispositivo.setMarca("Lenovo");
        dispositivo.setModelo("Empresarial");
        dispositivo.setNome("Mouse");
        dispositivo.setNumeroSerie(12345);
        
        transaction.begin();
        em.persist(dispositivo);
        transaction.commit();
        em.close();
        emf.close();
        
        
    }
}