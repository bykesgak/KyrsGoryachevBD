package model;
public class Session {
    public static User currentUser;

    public static boolean isAdmin() {
        return currentUser != null && "ADMIN".equals(currentUser.getRole());
    }

    public static boolean isUser() {
        return currentUser != null && "USER".equals(currentUser.getRole());
    }
}