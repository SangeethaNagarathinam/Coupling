package coupling.tightcoupling;

public class TightCoupling {
    static void main(String[] args) {
        UserManager userManager=new UserManager();
        System.out.println(userManager.getUserInfo());
    }
}
