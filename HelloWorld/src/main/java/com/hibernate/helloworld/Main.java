package com.hibernate.helloworld;

import com.hibernate.helloworld.model.User;
import com.hibernate.helloworld.repository.UserRepository;
import com.hibernate.helloworld.repository.UserRepository_;
import com.hibernate.helloworld.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;

public class Main {

    String[] names = {
            "Ayaan", "Meera", "Rohan", "Kavya", "Arjun", "Tanvi", "Dev", "Anika",
            "Siddharth", "Isha", "Neel", "Priya", "Veer", "Nisha", "Aryan", "Riya",
            "Om", "Sana", "Yash", "Diya", "Aditya", "Sanya", "Karan", "Shruti",
            "Rahul", "Anjali", "Dhruv", "Simran", "Ishaan", "Tara", "Jay", "Kriti",
            "Manav", "Pooja", "Arnav", "Sneha", "Tanish", "Mitali", "Kabir", "Neha"
    };

    String[] roles = {
            "Developer", "QA Engineer", "Product Manager", "UI/UX Designer", "DevOps Engineer", "Data Scientist",
            "Business Analyst", "Scrum Master", "Backend Engineer", "Frontend Engineer", "Database Administrator",
            "Cloud Architect", "Mobile Developer", "Security Analyst", "Technical Lead", "Solution Architect",
            "Software Engineer", "AI Engineer", "System Analyst", "IT Support", "Machine Learning Engineer",
            "Release Manager", "Full Stack Developer", "Network Engineer", "Site Reliability Engineer",
            "Tech Writer", "Data Engineer", "Penetration Tester", "Product Owner", "Automation Engineer",
            "Game Developer", "Blockchain Developer", "Embedded Systems Engineer", "Desktop Application Developer",
            "Hardware Engineer", "Research Scientist", "Application Support", "Infrastructure Engineer",
            "Platform Engineer", "System Administrator"
    };

    private final Logger logger = Logger.getLogger(Main.class.getName());

    public void start() {
        fetchTest();
    }

    public void fetchTest() {
        UserRepository repository = new UserRepository_(HibernateUtil.getStatelessSession());
        logger.info("User with Id 1 : " + repository.findUser(1).toString());
        logger.info("All Guest users : " + repository.findByRoleIgnoreCaseLike("Guest").toString());
    }

    public void save() {
        Session session = HibernateUtil.getSession();
        session.beginTransaction();
        User u1 = new User();
        u1.setDob(LocalDate.EPOCH);
        u1.setRole(roles[ThreadLocalRandom.current().nextInt(0, roles.length)]);
        u1.setName(names[ThreadLocalRandom.current().nextInt(0, names.length)]);
        session.persist(u1);
        session.getTransaction().commit();

    }


    public static void main(String[] args) {
        Main main = new Main();
        main.start();
    }
}