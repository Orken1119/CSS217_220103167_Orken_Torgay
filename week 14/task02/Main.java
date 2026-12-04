package week14.task02;

public class Main {
    public static void main(String[] args) {
        TextComponent base = new PlainText("hello pattern");

        TextComponent a = new BoldDecorator(new ItalicDecorator(new UpperCaseDecorator(base)));
        TextComponent b = new UpperCaseDecorator(new ItalicDecorator(new BoldDecorator(base)));

        System.out.println("Order A: " + a.render());
        System.out.println("Order B: " + b.render());
    }
}

