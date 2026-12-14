package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * The README's code is the samples' own: each of its java blocks is, character for character, a
 * file under examples/readme, which the build compiles with the specs for Java 11, the oldest Java
 * the SDK takes, so that the README shows only code that compiles against the SDK there.
 */
class ReadmeTest {

  private static final Pattern JAVA_BLOCK = Pattern.compile("```java\n(.*?)```\n", Pattern.DOTALL);

  @Test
  void eachJavaBlockOfTheReadmeIsASampleTheBuildCompiles() throws IOException {
    Path samples = Path.of("examples", "readme");
    List<String> names;
    try (Stream<Path> listed = Files.list(samples)) {
      names =
          listed
              .map(path -> path.getFileName().toString())
              .sorted()
              .collect(Collectors.toList());
    }
    Matcher block = JAVA_BLOCK.matcher(Files.readString(Path.of("README.md")));
    List<String> blocks = new ArrayList<>();
    while (block.find()) {
      blocks.add(block.group(1));
    }

    assertEquals(List.of("Receiver.java", "SendADocument.java"), names);
    assertEquals(
        List.of(
            Files.readString(samples.resolve("SendADocument.java")),
            Files.readString(samples.resolve("Receiver.java"))),
        blocks);
  }
}
