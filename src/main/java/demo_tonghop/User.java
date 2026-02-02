package demo_tonghop;

import java.util.Scanner;

public class User {
    private int id;
    private String username;
    private String password;

    public User() {
    }

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập id: ");
        id = Integer.parseInt(sc.nextLine());
        System.out.println("nhập username: ");
        username = sc.nextLine();
        System.out.println("nhập password: ");
        password = sc.nextLine();
    }

    @Override
    public String toString() {
        return "\n----------------\nid: "+id+"\nusername: "+username+"\npassword: "+password;
    }
}
