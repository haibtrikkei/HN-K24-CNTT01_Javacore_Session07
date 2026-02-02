package demo_tonghop;

import java.util.Scanner;

public class UserManager {
    private static User[] list;
    private static final int max = 100;
    private static int totalUsers;

    static{
        list = new User[max];
        totalUsers = 0;
    }

    public UserManager(){
    }
    public static void addUser(){
        if(totalUsers>=max){
            System.out.println("Danh sách đầy!");
            return;
        }

        User u = new User();
        u.input();
        list[totalUsers] = u;
        totalUsers++;
    }

    public static void displayUsers(){
        if(totalUsers==0){
            System.out.println("Chưa có user nào!");
            return;
        }
        for(int i=0;i<totalUsers;i++){
            System.out.println(list[i]);
        }
    }

    public static void searchUser(){
        if(totalUsers==0){
            System.out.println("Chưa có user nào!");
            return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập vào username cần tìm: ");
        String username = sc.nextLine();
        int found = 0;
        for(int i=0;i<totalUsers;i++){
            if(list[i].getUsername().equals(username)){
                found++;
                System.out.println(list[i]);
            }
        }
        System.out.println("Có "+found+" user được tìm thấy!");
    }

}
