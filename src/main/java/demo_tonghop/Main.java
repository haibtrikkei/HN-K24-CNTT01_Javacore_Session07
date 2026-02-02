package demo_tonghop;

public class Main {
    public static void main(String[] args) {
        UserManager.addUser();
        UserManager.addUser();
        UserManager.addUser();
        UserManager.addUser();
        UserManager.addUser();
        UserManager.addUser();

        UserManager.displayUsers();
        System.out.println("--------------------");
        UserManager.searchUser();
    }
}
