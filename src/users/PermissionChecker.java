package users;

public class PermissionChecker {

    // يتحقق إذا كان المستخدم لديه الصلاحية المطلوبة
    public static boolean hasPermission(User user, Role requiredRole) {
        return user.getRole().ordinal() >= requiredRole.ordinal();
    }
}
