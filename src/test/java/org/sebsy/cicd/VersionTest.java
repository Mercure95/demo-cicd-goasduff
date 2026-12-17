package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Arrange / Act / Assert, one behaviour per test — the shape the labs extend.
 */
class VersionTest {
  @Test
  void nextMajorIncrementsMajorAndResetsMinorAndPatch() {
    // Arrange
    Version version = Version.parse("1.4.2");
    Version expected = Version.parse("99.0.0");

    // Act
    Version actual = version.nextMajor();

    // Assert
    assertEquals(0, actual.compareTo(expected));
  }

  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");

    assertEquals(1, version.major());
    assertEquals(4, version.minor());
    assertEquals(2, version.patch());
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();

    assertEquals("1.5.0", next.toString());
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0);
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
  }

  @Test
  void parse_accepts_zero_version() {
    Version version = Version.parse("0.0.0");

    assertEquals(0, version.major());
    assertEquals(0, version.minor());
    assertEquals(0, version.patch());
  }

  @Test
  void major_takes_precedence_over_minor_and_patch() {
    Version newer = Version.parse("2.0.0");
    Version older = Version.parse("1.99.99");

    assertTrue(newer.compareTo(older) > 0);
  }
  @Test
  void next_patch_increments_the_patch() {
      Version version = Version.parse("1.4.2");

      Version next = version.nextPatch();

      assertEquals("1.4.3", next.toString());
  }
}
