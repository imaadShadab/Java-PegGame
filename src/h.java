interface Shape {
    void draw();
}
interface ColoredShape extends Shape {
    void setColor(String color);
}
class Circle implements ColoredShape {
    private String color;

    @Override
    public void draw() {
        System.out.println("Circle Draw");
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }}

    // Missing Part 
