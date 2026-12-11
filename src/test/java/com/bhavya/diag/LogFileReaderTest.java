package com.bhavya.diag;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Path;
// import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LogFileReaderTest {

    @Test
    void skipsCorruptedEntryAndReturnsValidOnes() throws IOException {
        LogFileReader reader = new LogFileReader();
        // List<LogEntry> entries = reader.read(Path.of("src/test/resources/sample-studio.log"));
        ParseResult result = reader.read(Path.of("src/test/resources/sample-studio.log"));


        assertEquals(4, result.getEntries().size());
        assertEquals("com.kms.katalon.core", result.getEntries().get(0).getBundle());
        assertTrue(result.getEntries().get(2).isError());

        assertEquals(1, result.getWarnings().size());
        assertTrue(result.getWarnings().get(0).contains("18"));


    }
}