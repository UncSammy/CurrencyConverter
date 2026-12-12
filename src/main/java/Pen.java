
public class Pen {

    public enum Color {
        RED("red"),
        GREEN("green"),
        BLUE("blue");

        private final String color;

        Color(String color) {
            this.color = color;
        }

        @Override
        public String toString() {
            return color;
        }
    }

    private Color color;
    private boolean capOn;

    // Default constructor
    public Pen() {
        this.color = Color.RED;
        this.capOn = true;
    }

    // Constructor with selected color
    public Pen(Color color) {
        this.color = color;
        this.capOn = true;
    }

    // Remove cap
    public void capOff() {
        capOn = false;
    }

    // Put cap on
    public void capOn() {
        capOn = true;
    }

    // Change pen color
    public void changeColor(Color color) {
        this.color = color;
    }

    // Draw with pen
    public String draw() {
        if (capOn) {
            return "";
        }

        return "Drawing " + color;
    }
}
