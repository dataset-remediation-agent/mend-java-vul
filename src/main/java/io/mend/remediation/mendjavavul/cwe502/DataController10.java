package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController10 {
  @GetMapping("/DataController10")
  public String load(@RequestParam String data) throws Exception {
    String userInput = InputHandler.getUserInput(data);
    InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(userInput));
    ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
    ObjectInputStream.ObjectInputFilter filter = ObjectInputStream.ObjectInputFilter.Config.createFilter("io.mend.remediation.mendjavavul.cwe502.User;!*");
    objectInputStream.setObjectInputFilter(filter);
    User user = (User) objectInputStream.readObject();
    return user.toString();
  }
}
