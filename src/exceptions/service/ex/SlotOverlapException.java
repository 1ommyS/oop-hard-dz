package exceptions.service.ex;

public class SlotOverlapException extends RuntimeException {
    public SlotOverlapException() {super("Невозможно создать слот: время пересекается с уже существующим.");
    }
}
