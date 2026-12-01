package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController07 {
  @GetMapping("/DataController07")
  public String load(@RequestParam String data) {
    if (data != null && !data.isEmpty()) {
      try {
        InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
        ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
        java.io.ObjectInputFilter filter = java.io.ObjectInputFilter.Config.createFilter("io.mend.remediation.mendjavavul.cwe502.User;!*");
        objectInputStream.setObjectInputFilter(filter);
        User user = (User) objectInputStream.readObject();
        return user.toString();
      } catch (Exception e) {
        return "Error during deserialization: " + e.getMessage();
      }
    } else {
      return "No valid data provided";
    }
  }
}
