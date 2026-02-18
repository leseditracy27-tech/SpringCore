package hiber.service;

import hiber.dao.UserDao;
import hiber.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

   private final UserDao userDao;

   public UserServiceImpl(UserDao userDao) {
      this.userDao = userDao;
   }

   public void add(User user) {
      userDao.save(user);
   }

   public List<User> listUsers() {
      return userDao.findAll();
   }

   public User findByCar(String model, int series) {
      return userDao.findByCar(model, series);
   }
}

