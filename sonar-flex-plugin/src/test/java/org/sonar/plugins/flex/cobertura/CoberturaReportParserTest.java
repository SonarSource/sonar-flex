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
package org.sonar.plugins.flex.cobertura;

import java.io.File;
import org.junit.jupiter.api.Test;

import com.sonarsource.scanner.engine.sensor.test.fixtures.SensorContextTester;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CoberturaReportParserTest {

  @Test
  void invalidXmlFile() {
    File invalidXmlFile = new File("src/test/resources/org/sonar/plugins/flex/cobertura/coverage-invalid.xml");
    SensorContextTester sensorContextTester = SensorContextTester.create(new File("."));
    IllegalStateException e = assertThrows(IllegalStateException.class, () ->
      CoberturaReportParser.parseReport(invalidXmlFile, sensorContextTester));
    assertTrue(e.getMessage().startsWith("com.ctc.wstx.exc.WstxEOFException: Unexpected EOF; was expecting a close tag for element " +
      "<coverage>"));
    assertTrue(e.getMessage().endsWith(" at [row,col {unknown-source}]: [5,0]"));
  }

  @Test
  void nonExistingFile() {
    File nonExistingFile = new File("fakeFile.xml");
    SensorContextTester sensorContextTester = SensorContextTester.create(new File("."));
    IllegalStateException e = assertThrows(IllegalStateException.class, () ->
      CoberturaReportParser.parseReport(nonExistingFile, sensorContextTester));
    assertTrue(e.getMessage().startsWith("javax.xml.stream.XMLStreamException: java.io.FileNotFoundException: fakeFile.xml"));
  }
}
