public class SpoiledProductException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public SpoiledProductException(Edible food) {
        super(food.toString());
    }

    @Override
    public String getMessage() {
        return "Барон отложил испорченную еду: " + super.getMessage();
    }
}
