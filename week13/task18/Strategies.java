package week13.task18;

interface LogParserStrategy {
    String parse(String raw);
}

class JsonLogParser implements LogParserStrategy {
    @Override
    public String parse(String raw) {
        return raw.startsWith("{") ? raw : null;
    }
}

class SyslogParser implements LogParserStrategy {
    @Override
    public String parse(String raw) {
        return raw.contains(":") ? raw.trim() : null;
    }
}

interface RedactionStrategy {
    String redact(String parsed);
}

class MaskPiiStrategy implements RedactionStrategy {
    @Override
    public String redact(String parsed) {
        return parsed.replaceAll("\\b\\d{3}-\\d{2}-\\d{4}\\b", "***-**-****");
    }
}

class HashIdentifierStrategy implements RedactionStrategy {
    @Override
    public String redact(String parsed) {
        return parsed.replaceAll("user=[a-zA-Z0-9_]+", "user=#" + Math.abs(parsed.hashCode() % 9999));
    }
}
