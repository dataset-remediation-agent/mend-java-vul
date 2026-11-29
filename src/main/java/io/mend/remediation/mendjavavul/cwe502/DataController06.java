package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController06 {
  @GetMapping("/DataController06")
  public String load(@RequestParam String data) {
    try {
      if (data != null && !data.isEmpty()) {
        InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
        ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
        User user = (User) objectInputStream.readObject();
        return user.toString();
      } else {
        return "No valid data provided";
      }
    } catch (Exception e) {
      return "Error during deserialization: " + e.getMessage();
    }
  }
}
