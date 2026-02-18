package hiber.dao;

import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import javax.persistence.TypedQuery;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class UserDaolmp implements UserDao {

   @PersistenceContext
   private EntityManager em;

   @Override
   public void save(User user) {
      em.persist(user);
   }

   @Override
   public List<User> findAll() {
      return em.createQuery("from User", User.class).getResultList();
   }

   @Override
   public User findByCar(String model, int series) {
      TypedQuery<User> q = em.createQuery(
              "select u from User u where u.car.model = :model and u.car.series = :series",
              User.class
      );
      q.setParameter("model", model);
      q.setParameter("series", series);
      return q.getSingleResult();
   }
}
