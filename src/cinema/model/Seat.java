package cinema.model;

public record Seat(int row, int number) {

    public Seat {
        if (row <= 0 || number <= 0) {
            throw new IllegalArgumentException("Row/number must be greater than 0");
        }
    }
}
