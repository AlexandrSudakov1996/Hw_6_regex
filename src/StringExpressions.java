public class StringExpressions {

    public static boolean isNumber(String s) {
        return s.matches("^-?(0|[1-9]\\d*)(\\.\\d+)?$");
    }

    public static boolean isEmailCoIlMailRu(String s) {
        return s.matches("^[^\\s,]+@[A-Za-z0-9-]+\\.(co\\.il|mail\\.ru)$");
    }
}