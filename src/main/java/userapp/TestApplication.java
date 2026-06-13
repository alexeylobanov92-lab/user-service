package userapp;

import config.HibernateUtil;
import console.ConsoleInterface;

public class TestApplication {
    public static void main(String[] args) {
        ConsoleInterface console = new ConsoleInterface();
        console.start();
        HibernateUtil.shutdown();
    }
}
