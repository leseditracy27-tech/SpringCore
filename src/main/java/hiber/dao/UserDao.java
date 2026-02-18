package hiber.dao;

import hiber.model.User;
import java.util.List;

public interface UserDao {
   void save(User user);
   List<User> findAll();
   User findByCar(String model, int series);
}
