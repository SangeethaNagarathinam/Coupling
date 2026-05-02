package challenge;

import coupling.loosecoupling.UserDataProvider;
import coupling.loosecoupling.UserDatabaseProvider;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    static void main(String[] args) {

//        UserDataProvider databaseProvider = new UserDatabaseProvider();
//        UserManager userManagaerWithDB = UserManager(databaseProvider);
//        System.out.println(userManagaerWithDB.getUserInfo());
        ApplicationContext context
                = new ClassPathXmlApplicationContext("applicationChallenge.xml");
        UserManager wsManager = (UserManager) context.getBean("wsManager");
        System.out.println(wsManager.getUserInfo());
        UserManager dbManager = (UserManager) context.getBean("dbManager");
        System.out.println(dbManager.getUserInfo());

    }
}
