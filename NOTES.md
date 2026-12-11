## Daily log

### Day 1 · Mon 23 Nov 2026: Project setup and first class

**Goal:**
 - Implementing Java code, setting up the pom.xml and running the tests through maven.

**What I built:**
 - Created LogEntry (models one Eclipse .log entry) and LogEntryTest, which checks its behavior. The test depends on the class, not the other way round.
 - Initially understood the variable declarations and constructor creation.

**What I learned:**
- Maven lifecycle: phases run in a fixed order (validate → compile → test → package); mvn test runs every phase up to and including test. There is no run phase.
- Constructor should have the same name as the class
- Constructor Should not have a return type
- this.severity = severity; means "my field (this.severity) gets the value passed in (severity)"
- final is a promise that the field is assigned exactly once, before the constructor finishes. The compiler checks every path through the constructor. When the constructor ends and message was never assigned, the promise is broken, so Java refuses to build.
- final turns a runtime bug into a compile error. Compile errors are the cheapest bugs to fix.


**What confused me / still unclear:**
 - Need to understand more on creating and the use of constructors.
 - Need to understand more on the variable declaration and the modifiers.

**Link to Katalon (where I've seen this in tickets or the product):**
 - Studio's .metadata/.log uses severity 4 for errors; I see these in customer startup tickets.

**Commits:**
 - 5887d29 (LogEntry + tests)

---

### Day 2 · Mon 23 Nov 2026: Parsing !ENTRY lines into LogEntry

**Goal:**
- Turn the raw text of an Eclipse `.log` entry (`!ENTRY` + `!MESSAGE` lines) into a `LogEntry` object, and handle broken lines safely.

**What I built:**
- `LogEntryParser.parse(entryLine, messageLine)` reads the bundle, severity and message from raw log text.
- `LogParseException`, my own exception for lines that aren't valid `!ENTRY` lines.
- `LogEntryParserTest` with 3 tests: bundle + severity, message without prefix, and rejecting a truncated line.

**What I learned:**
- jshell: Java's interactive console for trying code before writing a class.
- `split(" ")` cuts a String at each space and returns an array. `split("\\s+")` treats one or more spaces as one separator, so double spaces in a customer log don't shift the indexes.
- Arrays start at index 0. Reading an index that doesn't exist throws `ArrayIndexOutOfBoundsException`.
- Everything from `split` is a String. `"4" + 1` gives `"41"` (joins text); `Integer.parseInt("4") + 1` gives `5`.
- `Integer.parseInt("four")` throws `NumberFormatException`.
- `substring("!MESSAGE ".length())` is better than `substring(9)`: no magic number, and it explains itself.
- Single responsibility: `LogEntry` holds data, `LogEntryParser` reads text. If the log format changes, only the parser changes.
- A method's parameters should be its real inputs: the parser takes raw lines, not values that were already parsed.
- `return null` as a temporary placeholder compiles, but leads to `NullPointerException`. Java 17 says which variable was null ("because entry is null").
- Failure vs Error in test results: Failure = an assertion ran and the value was wrong. Error = an exception crashed the test.
- `assertThrows(X.class, () -> ...)` checks that code throws an exception. `() -> ...` is a lambda: code passed in to run later.
- Custom exception: `extends RuntimeException` means "is a kind of"; `super(message)` passes the message to the parent class.
- `return` gives back a normal result; `throw` stops the method and signals an error. `new` creates an object from a class.
- Validate before you use: check `parts.length < 3` before reading `parts[2]`.
- Test inputs must match the assertions, and different tests should use different inputs so hard-coded shortcuts get caught.
- zsh: `!` inside double quotes triggers history expansion. Use single quotes in commit messages that contain `!`.
- Maven output: the useful part is in `Results:` above `BUILD FAILURE`. Fix the first compile error first; later ones are often knock-on effects.

**What confused me / still unclear:**
-

**Link to Katalon:**
- Customer `.metadata/.log` files can be truncated or corrupted. A tool that reads them must fail with a clear message, not a raw `ArrayIndexOutOfBoundsException`.
- Studio stack traces on Java 17 include the "because ... is null" detail. Look for it in tickets.

**Commits:**
- 6297397 (LogEntryParser + tests)
-

---