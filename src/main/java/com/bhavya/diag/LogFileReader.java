package com.bhavya.diag;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class LogFileReader {

    private final LogEntryParser parser = new LogEntryParser();

    public ParseResult read(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<LogEntry> entries = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        for (int j = 0; j < lines.size() - 1; j++) {
            if (lines.get(j).startsWith("!ENTRY")) {

                try {

                LogEntry entry = parser.parse(lines.get(j), lines.get(j+1));
                entries.add(entry);
            
                } catch (LogParseException e) {
                    warnings.add("line " + (j + 1) + ": " + e.getMessage());
                }
            
            }
        }
        return new ParseResult(entries, warnings);
    }
}