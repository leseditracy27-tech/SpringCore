package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

   public static void main(String[] args) {

      AnnotationConfigApplicationContext context =
              new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.add(new User("John", "Doe", "john@mail.com", new Car("BMW", 5)));
      userService.add(new User("Anna", "Smith", "anna@mail.com", new Car("Audi", 7)));
      userService.add(new User("Mike", "Brown", "mike@mail.com", new Car("Tesla", 3)));

      userService.listUsers().forEach(u -> {
         System.out.println(u.getFirstName() + " owns " + u.getCar().getModel());
      });

      User owner = userService.findByCar("BMW", 5);
      System.out.println("Owner of BMW 5 is: " + owner.getFirstName());

      context.close();
   }
}

