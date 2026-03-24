package controller;

import model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UserController {

    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // Uncomment one operation at a time while running the lab.
        addUser(session);
        // findUser(session, 3);
        // updateUser(session, 3);
        // deleteUser(session, 4);

        session.close();
        factory.close();
    }

    public static void addUser(Session session) {
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            User uOne = new User("Moh Haseeb", "haseeb@gmail.com", "has123", 20, 2000.69, "NYC");
            User uTwo = new User("James Santana", "James@gmail.com", "James123", 25, 2060.69, "Dallas");
            User uThree = new User("AH Shahparan", "Shahparan@gmail.com", "Shahparan123", 30, 3060.69, "Chicago");
            User uFour = new User("Christ", "christ@gmail.com", "147852", 35, 35000.3, "NJ");
            User uFive = new User("Sid", "sid@gmail.com", "s258", 29, 4000.36, "LA");

            session.persist(uOne);
            session.persist(uTwo);
            session.persist(uThree);
            session.persist(uFour);
            session.persist(uFive);

            transaction.commit();
            System.out.println("Users saved successfully.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public static void findUser(Session session, int userId) {
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            User user = session.get(User.class, userId);

            if (user == null) {
                System.out.println("No user found with id " + userId);
            } else {
                System.out.println("FullName: " + user.getFullName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Password: " + user.getPassword());
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public static void updateUser(Session session, int userId) {
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            User user = session.get(User.class, userId);

            if (user == null) {
                System.out.println("No user found with id " + userId + " to update.");
            } else {
                user.setEmail("mhaseeb@perscholas.com");
                user.setFullName("M Haseeb");
                user.setPassword("123456");
                session.merge(user);
                System.out.println("User updated successfully.");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public static void deleteUser(Session session, int userId) {
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            User user = session.get(User.class, userId);

            if (user == null) {
                System.out.println("No user found with id " + userId + " to delete.");
            } else {
                session.remove(user);
                System.out.println("User deleted successfully.");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}

