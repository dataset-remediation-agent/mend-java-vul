package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController05 {
  @GetMapping("/DataController05")
  public String load(@RequestParam String data) throws Exception {
    User user = deserializeInput(data);
    return user.toString();
  }

  private User deserializeInput(String data) throws Exception {
    InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
    ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
    java.io.ObjectInputFilter filter = java.io.ObjectInputFilter.Config.createFilter("io.mend.remediation.mendjavavul.cwe502.User;!*");
    objectInputStream.setObjectInputFilter(filter);
    return (User) objectInputStream.readObject();
  }
}
