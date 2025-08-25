package javaclass.Week6;

// Enum for User Roles
enum UserRole {
    ADMIN(new String[]{"add_user", "delete_user", "edit_content", "view_content"}),
    MODERATOR(new String[]{"edit_content", "view_content"}),
    USER(new String[]{"view_content"}),
    GUEST(new String[]{}); // No permissions

    private String[] permissions;

    // Constructor
    UserRole(String[] permissions) {
        this.permissions = permissions;
    }

    // Method to check if the role has a given permission
    public boolean hasPermission(String permission) {
        for (String p : permissions) {
            if (p.equalsIgnoreCase(permission)) {
                return true;
            }
        }
        return false;
    }
}

// Main class to test
public class userRoleManagement {
    public static void main(String[] args) {
        UserRole currentRole = UserRole.ADMIN;

        System.out.println("Role: " + currentRole);

        System.out.println("Can add user? " + currentRole.hasPermission("add_user"));
        System.out.println("Can delete user? " + currentRole.hasPermission("delete_user"));
        System.out.println("Can edit content? " + currentRole.hasPermission("edit_content"));
        System.out.println("Can view content? " + currentRole.hasPermission("view_content"));
        System.out.println("Can hack server? " + currentRole.hasPermission("hack_server")); // Should be false
    }
}
