package com.bhavya.diag;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ParseResult {

    private final List<LogEntry> entries;
    private final List<String> warnings;

    public ParseResult(List<LogEntry> entries, List<String> warnings) {
        this.entries = entries;
        this.warnings = warnings;
    }

    public List<LogEntry> getEntries() {
        return entries;
    }

    public List<String> getWarnings() {
        return warnings;
    }
}