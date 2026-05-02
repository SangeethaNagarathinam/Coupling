package coupling.loosecoupling;



public class LooseCoupling {
    static void main(String[] args) {
        UserDataProvider databaseProvider = new UserDatabaseProvider();
        UserManager userManagaerWithDB = new UserManager(databaseProvider);
        System.out.println(userManagaerWithDB.getUserInfo());

        UserDataProvider webserviceProvider = new WebServiceDataProvider();
        UserManager userManagaerWithWebservice = new UserManager(webserviceProvider);
        System.out.println(userManagaerWithWebservice.getUserInfo());

    }
}
