package week13.task18;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        LogIngestionFacade ingest = new LogIngestionFacade(new JsonLogParser(), new MaskPiiStrategy());
        ingest.ingestBatch(List.of(
            "{\"user\":\"orken\",\"ssn\":\"123-45-6789\"}",
            "bad-line"
        ));

        ingest.setStrategies(new SyslogParser(), new HashIdentifierStrategy());
        ingest.ingestBatch(List.of("sshd: login ok user=orken"));
    }
}

