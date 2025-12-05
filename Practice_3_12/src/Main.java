
void main() {
        Logger logger = new Logger();

        logger.log("Программа запущена");
        // → [INFO] Программа запущена

        logger.log("Пользователь %s вошёл в систему", "admin");
        // → [INFO] Пользователь admin вошёл в систему

        logger.log(LogLevel.WARNING, "Низкий уровень памяти: %d МБ", 128);
        // → [WARNING] Низкий уровень памяти: 128 МБ

}
