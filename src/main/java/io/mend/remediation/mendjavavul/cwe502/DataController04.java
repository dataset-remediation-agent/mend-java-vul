package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController04 {
  @GetMapping("/DataController04")
  public String load(@RequestParam String data) {
    try {
      InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
      ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
      ObjectInputStream.ObjectInputFilter filter = ObjectInputStream.ObjectInputFilter.Config.createFilter("io.mend.remediation.mendjavavul.cwe502.User;!*");
      ObjectInputStream.ObjectInputFilter.Config.setObjectInputFilter(filter);
      User user = (User) objectInputStream.readObject();
      return user.toString();
    } catch (Exception e) {
      return "Error: Failed to load user data";
    }
  }
}
