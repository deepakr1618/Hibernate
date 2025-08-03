package com.hibernate.helloworld.util;

import com.hibernate.helloworld.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.hibernate.cfg.Configuration;

import java.util.Properties;

public class HibernateUtil {
    public static final String YOUR_HOST = "0.0.0.0";
    public static final String YOUR_PORT = "3306";
    public static final String YOUR_DBNAME = "demo";
    private static HibernateUtil instance = null;
    Configuration configuration = null;
    SessionFactory sessionFactory;

    private HibernateUtil() {
        Properties prop= new Properties();

        prop.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        prop.setProperty("hibernate.connection.username", "root");
        prop.setProperty("hibernate.connection.password", "sakila");
        prop.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        prop.setProperty("hibernate.connection.url", "jdbc:mysql://" + YOUR_HOST + ":" + YOUR_PORT + "/" + YOUR_DBNAME);
        prop.setProperty("hibernate.show_sql", "true"); //If you wish to see the generated sql query
        prop.setProperty("hibernate.use_sql_comments", "true");
        prop.setProperty("hibernate.format_sql", "true");
        prop.setProperty("hibernate.hbm2ddl.auto", "update");

        configuration = new Configuration().addProperties(prop);
        configuration.addAnnotatedClass(User.class);
        sessionFactory = configuration.buildSessionFactory();
    }

    public static Session getSession() {
        getInstance();
        return instance.sessionFactory.openSession();
    }

    public static StatelessSession getStatelessSession() {
        getInstance();
        return instance.sessionFactory.openStatelessSession();
    }

    private static void getInstance() {
        if(instance == null) {
            synchronized (HibernateUtil.class) {
                if(instance == null) {
                    instance = new HibernateUtil();
                }
            }
        }
    }

}
