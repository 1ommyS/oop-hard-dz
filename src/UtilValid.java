public class UtilValid { // Зачем он вообще нужен если я сделал все в интерфейсе
    public static String notBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Строка не соответсвует треованиям ");
        }
        return value.trim();
    }

    public static void positive(long value) {
        if (value < 0) throw new IllegalArgumentException("Число должно быть больше 0");
    }

    public static void requereBefore(long start, long end) {
        if (start >= end) throw new IllegalArgumentException("Старт не должен быть больше конца");
    }
}

