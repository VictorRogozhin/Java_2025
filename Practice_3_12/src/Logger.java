class Logger {
// Лог с одним сообщением
public void log(String message) {
    System.out.println("[INFO] " + message);
}

// Лог с форматированием
public void log(String format, Object... args) {
    String formatted = String.format(format, args);
    System.out.println("[INFO] " + formatted);
}

// Лог с уровнем
public void log(LogLevel level, String format, Object... args) {
    String formatted = String.format(format, args);
    System.out.println("[" + level + "] " + formatted);
}

}

enum LogLevel {
    INFO,
    WARNING,
    ERROR
}