package io.mend.remediation.mendjavavul.cwe22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockServletContext;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FileControllerTests {

  @Test
  void testFileController01() throws IOException {
    File file = new File("src/test/resources/testfiles/file1.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController01();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file1.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController02() throws IOException {
    File file = new File("src/test/resources/testfiles/abc/file2.txt");
    if (!file.exists()) {
      file.getParentFile().mkdirs();
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController02();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("path", "file2.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }


  @Test
  void testFileController03() throws IOException {
    File file = new File("src/test/resources/testfiles/file3.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController03();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file3.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController04() throws IOException {
    File file = new File("src/test/resources/testfiles/file4.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController04();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file4.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController05() throws IOException {
    File file = new File("src/test/resources/testfiles/file5.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController05();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file5.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController06() throws IOException {
    File file = new File("src/test/resources/testfiles/file6.abc");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController06();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("file", "file6"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController07() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "file7.txt").toString());
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController07();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file7.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController08() throws IOException {
    File file = new File("src/test/resources/testfiles/file8.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController08();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file8.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController09() throws IOException {
    File file = new File("src/test/resources/testfiles/file9.a.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController09();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file9-a.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController10() throws IOException {
    File file = new File("src/test/resources/testfiles/file10.txt");
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController10();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file10.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController11() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "pdf", "file11.pdf").toString());
    if (!file.exists()) {
      file.getParentFile().mkdirs();
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController11();
    fileController.setServletContext(new MockServletContext());
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file11"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController12() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "pdf", "file12.pdf").toString());
    if (!file.exists()) {
      file.getParentFile().mkdirs();
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController12();
    fileController.setServletContext(new MockServletContext());
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file12"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController13() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "pdf", "file13.pdf").toString());
    if (!file.exists()) {
      file.getParentFile().mkdirs();
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController13();
    fileController.setServletContext(new MockServletContext());
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file13"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController14() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "pdf", "file14.pdf").toString());
    if (!file.exists()) {
      file.getParentFile().mkdirs();
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController14();
    fileController.setServletContext(new MockServletContext());
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file14"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

  @Test
  void testFileController15() throws IOException {
    File file = new File(Path.of(System.getProperty("java.io.tmpdir") , "file15.txt").toString());
    if (!file.exists()) {
      Assertions.assertTrue(file.createNewFile());
    }
    var fileController = new FileController15();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("filename", "file15.txt"));
    var success = fileController.deleteFile(request);
    assertEquals(200, success.getStatusCode().value());
  }

}
