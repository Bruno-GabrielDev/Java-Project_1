package ExNamingConv;

public class NamingConventions {

    private NamingConventions() {}

    public enum Convention {
        VARIABLE, CONSTANT, CLASS, METHOD
    }

    public static boolean isFollowingConvention(String name, Convention convention) {
        if (name == null || name.isEmpty()) {
            return false;
        }

        return switch (convention) {
            case VARIABLE, METHOD -> Character.isLowerCase(name.charAt(0)) && !name.contains(" ");
            case CONSTANT -> name.equals(name.toUpperCase()) && name.contains("_");
            case CLASS -> Character.isUpperCase(name.charAt(0)) && !name.contains("_");
        };
    }

    public static String fromConstToVar(String constName) {
        if (!isFollowingConvention(constName, Convention.CONSTANT)) {
            return null;
        }
        String[] parts = constName.toLowerCase().split("_");
        StringBuilder varName = new StringBuilder(parts[0]);
        for (int i = 1; i < parts.length; i++) {
            varName.append(Character.toUpperCase(parts[i].charAt(0)))
                    .append(parts[i].substring(1));
        }
        return varName.toString();
    }

    public static String fromVarToConst(String varName) {
        if (!isFollowingConvention(varName, Convention.VARIABLE)) {
            return null;
        }
        StringBuilder constName = new StringBuilder();
        for (char c : varName.toCharArray()) {
            if (Character.isUpperCase(c)) {
                constName.append("_");
            }
            constName.append(Character.toUpperCase(c));
        }
        return constName.toString();
    }

    public static boolean isValidJavaIdentifier(String identifier) {
        if (identifier == null || identifier.isEmpty() || !Character.isJavaIdentifierStart(identifier.charAt(0))) {
            return false;
        }
        for (int i = 1; i < identifier.length(); i++) {
            if (!Character.isJavaIdentifierPart(identifier.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isFollowingConvention("myVariable", Convention.VARIABLE));
        System.out.println(isFollowingConvention("MAX_SIZE", Convention.CONSTANT));
        System.out.println(fromConstToVar("MAX_SIZE"));
        System.out.println(fromVarToConst("maxSize"));
        System.out.println(isValidJavaIdentifier("_value123"));
        System.out.println(isValidJavaIdentifier("123Invalid"));
    }
}
