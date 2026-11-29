package io.mend.remediation.mendjavavul.cwe502;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Base64;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

@Slf4j
class DataControllerTests {

  private String serializeUser(User user) {
    try {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
      objectOutputStream.writeObject(user);
      objectOutputStream.close();
      return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    } catch (IOException e) {
      log.error("Serialization failed", e);
    }
    return "";
  }

  private User getTestUser() {
    User user = new User("testUser", "testUser@testemail.com");
    return user;
  }

  @Test
  void testDataController01() throws Exception {
    DataController01 dataController01 = new DataController01();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController01.load(serializedUser);
    log.info("DataController01 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController02() throws Exception {
    DataController02 dataController02 = new DataController02();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController02.load(serializedUser);
    log.info("DataController02 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController03() throws Exception {
    DataController03 dataController03 = new DataController03();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController03.load(serializedUser);
    log.info("DataController03 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController04() throws Exception {
    DataController04 dataController04 = new DataController04();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController04.load(serializedUser);
    log.info("DataController04 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController05() throws Exception {
    DataController05 dataController05 = new DataController05();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController05.load(serializedUser);
    log.info("DataController05 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController06() {
    DataController06 dataController06 = new DataController06();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController06.load(serializedUser);
    log.info("DataController06 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController07() {
    DataController07 dataController07 = new DataController07();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController07.load(serializedUser);
    log.info("DataController07 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController08() throws Exception {
    DataController08 dataController08 = new DataController08();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController08.load(serializedUser);
    log.info("DataController08 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController09() throws Exception {
    DataController09 dataController09 = new DataController09();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController09.load(serializedUser);
    log.info("DataController09 result: " + result);
    assertEquals(user.toString(), result);
  }

  @Test
  void testDataController10() throws Exception {
    DataController10 dataController10 = new DataController10();
    User user = getTestUser();
    String serializedUser = serializeUser(user);
    String result = dataController10.load(serializedUser);
    log.info("DataController10 result: " + result);
    assertEquals(user.toString(), result);
  }
}
