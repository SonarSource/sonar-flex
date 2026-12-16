/*
 * SonarQube Flex Plugin
 * Copyright (C) SonarSource Sàrl
 * mailto:info AT sonarsource DOT com
 *
 * You can redistribute and/or modify this program under the terms of
 * the Sonar Source-Available License Version 1, as published by SonarSource Sàrl.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the Sonar Source-Available License for more details.
 *
 * You should have received a copy of the Sonar Source-Available License
 * along with this program; if not, see https://sonarsource.com/license/ssal/
 */
package org.sonar.flex.checks;

import java.io.File;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CommentRegularExpressionCheckTest {

  @Test
  void test() {
    CommentRegularExpressionCheck check = new CommentRegularExpressionCheck();

    check.regularExpression = "(?i).*TODO.*";
    check.message = "Avoid TODO";

    FlexVerifier.verify(new File("src/test/resources/checks/CommentRegularExpression.as"), check);
  }

  @Test
  void test_default_regex() {
    FlexVerifier.verifyNoIssue(new File("src/test/resources/checks/CommentRegularExpressionDefault.as"), new CommentRegularExpressionCheck());
  }

  @Test
  void test_bad_regex() {
    CommentRegularExpressionCheck check = new CommentRegularExpressionCheck();

    check.regularExpression = "[a-z";
    check.message = "Avoid TODO";

    final File file = new File("src/test/resources/checks/CommentRegularExpression.as");
    RuntimeException e = assertThrows(RuntimeException.class, () -> FlexVerifier.verify(file, check));
    assertEquals("Unable to compile regular expression: [a-z", e.getMessage());
  }

}
