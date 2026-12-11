package com.bhavya.diag;

public class LogEntryParser {
    public LogEntry parse(String entryLine, String messageLine) {
        String [] parts = entryLine.split("\\s+");
        // String [] parts = entryLine.split(" ");

        if (parts.length<3 || !parts[0].equals("!ENTRY")) {
            throw new LogParseException("Not a valid !ENTRY line: "+entryLine+" ");
        }

        String bundle = parts [1];
        int severity = Integer.parseInt(parts [2]);

        // String message = messageLine.substring(9);
        String message = messageLine.substring("!MESSAGE ".length());

        return new LogEntry(bundle, severity, message);
    }
}