package week13.task18;

import java.util.List;

public class LogIngestionFacade {
    private final StreamReader reader = new StreamReader();
    private final SchemaValidator validator = new SchemaValidator();
    private final BatchBuffer buffer = new BatchBuffer();
    private final SiemForwarder siem = new SiemForwarder();
    private LogParserStrategy parser;
    private RedactionStrategy redactor;

    public LogIngestionFacade(LogParserStrategy parser, RedactionStrategy redactor) {
        this.parser = parser;
        this.redactor = redactor;
    }

    public void setStrategies(LogParserStrategy parser, RedactionStrategy redactor) {
        this.parser = parser;
        this.redactor = redactor;
    }

    public void ingestBatch(List<String> rawEvents) {
        for (String line : reader.readAll(rawEvents)) {
            String parsed = parser.parse(line);
            if (!validator.valid(parsed)) continue;
            buffer.add(redactor.redact(parsed));
        }
        List<String> batch = buffer.flush();
        if (batch.isEmpty()) return;

        for (int retry = 0; retry < 3; retry++) {
            if (siem.send(batch)) break;
        }
    }
}

