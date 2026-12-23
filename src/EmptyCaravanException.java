public class EmptyCaravanException extends Exception {
    private static final long serialVersionUID = 1L;
    private final int day;

    public EmptyCaravanException(int day) {
        this.day = day;
    }

    @Override
    public String getMessage() {
        return "День " + day + ". В караване не осталось свежей еды. Барон остался голодным.";
    }
}
