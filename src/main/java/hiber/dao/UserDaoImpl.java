package hiber.dao;

import hiber.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public void save(User user) {
        getSession().save(user);
    }

    @Override
    public List<User> findAll() {
        return getSession()
                .createQuery("from User", User.class)
                .getResultList();
    }

    @Override
    public User findByCar(String model, int series) {
        return getSession()
                .createQuery(
                        "select u from User u where u.car.model = :model and u.car.series = :series",
                        User.class
                )
                .setParameter("model", model)
                .setParameter("series", series)
                .uniqueResult();
    }
}
