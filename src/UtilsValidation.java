

public class UtilsValidation {

    static boolean notBlank(String str) {
        return str.trim().length() > 0;
    }

    static boolean positive(long value) {
        return value > 0;
    }

    static boolean requireBefore(long start, long end) {
        return start >= end;
    }
}
