package hiber.dao;

import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.persistence.*;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class UserDaoImp implements UserDao {


   @Autowired
   private SessionFactory sessionFactory;

   @Override
   public void add(User user) {
      sessionFactory.getCurrentSession().save(user);
   }

   @Override
   @SuppressWarnings("unchecked")
   public List<User> listUsers() {
      TypedQuery<User> query=sessionFactory.getCurrentSession().createQuery("from User");
      return query.getResultList();
   }

   @Override
   public List<User> getUserByCar(String model, int series) {
      String hql = "SELECT user FROM User user JOIN user.car car WHERE car.series = :series AND car.model = :model";

      TypedQuery<User> typedQuery = sessionFactory.getCurrentSession().createQuery(hql, User.class);

      typedQuery.setParameter("series", series);
      typedQuery.setParameter("model", model);

      List<User> users = typedQuery.getResultList();

      for(User user: users)
         System.out.println(user);

       return users;
   }
}
