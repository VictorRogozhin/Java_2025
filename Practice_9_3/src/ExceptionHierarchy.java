// Создаем иерархию исключений
class BaseException extends Exception {
    public BaseException(String message) {
        super(message);
    }
}

class MiddleException extends BaseException {
    public MiddleException(String message) {
        super(message);
    }
}

class SpecificException extends MiddleException {
    public SpecificException(String message) {
        super(message);
    }
}