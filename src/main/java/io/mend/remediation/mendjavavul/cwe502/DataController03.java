package io.mend.remediation.mendjavavul.cwe502;

import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController03 {
  @GetMapping("/DataController03")
  public String load(@RequestParam String data) throws Exception {
    if (data != null && !data.isEmpty()) {
      InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
      ObjectInputStream filteredStream = new ObjectInputStream(inputStream) {
        @Override
        protected Class<?> resolveClass(java.io.ObjectStreamClass desc) throws IOException, ClassNotFoundException {
          String className = desc.getName();
          if (!"io.mend.remediation.mendjavavul.cwe502.User".equals(className)) {
            throw new InvalidClassException("Unauthorized deserialization attempt for class: " + className);
          }
          return super.resolveClass(desc);
        }
      };
      User user = (User) filteredStream.readObject();
      return user.toString();
    }
    return "No valid data provided";
  }
}
