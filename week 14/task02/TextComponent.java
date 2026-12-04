package week14.task02;

public interface TextComponent {
    String render();
}

class PlainText implements TextComponent {
    private final String text;

    PlainText(String text) {
        this.text = text;
    }

    @Override
    public String render() { return text; }
}

class BoldDecorator implements TextComponent {
    private final TextComponent inner;
    BoldDecorator(TextComponent inner) { this.inner = inner; }
    @Override public String render() { return "<b>" + inner.render() + "</b>"; }
}

class ItalicDecorator implements TextComponent {
    private final TextComponent inner;
    ItalicDecorator(TextComponent inner) { this.inner = inner; }
    @Override public String render() { return "<i>" + inner.render() + "</i>"; }
}

class UpperCaseDecorator implements TextComponent {
    private final TextComponent inner;
    UpperCaseDecorator(TextComponent inner) { this.inner = inner; }
    @Override public String render() { return inner.render().toUpperCase(); }
}

