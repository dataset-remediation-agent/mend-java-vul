package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController08 {
  @GetMapping("/DataController08")
  public String load(@RequestParam String data) throws Exception {
    String userInput = getUserInput(data);
    InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(userInput));
    try (ObjectInputStream objectInputStream = new SafeObjectInputStream(inputStream)) {
      User user = (User) objectInputStream.readObject();
      return user.toString();
    }
  }

  private String getUserInput(String data) {
    return data;
  }

  private static final class SafeObjectInputStream extends ObjectInputStream {

    SafeObjectInputStream(InputStream in) throws java.io.IOException {
      super(in);
    }

    @Override
    protected Class<?> resolveClass(java.io.ObjectStreamClass desc)
        throws java.io.IOException, ClassNotFoundException {
      String name = desc.getName();
      if (!"io.mend.remediation.mendjavavul.cwe502.User".equals(name)) {
        throw new java.io.InvalidClassException("Unauthorized deserialization attempt", name);
      }
      return super.resolveClass(desc);
    }
  }

}
