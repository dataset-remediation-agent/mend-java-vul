package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController02 {
  @GetMapping("/DataController02")
  public String load(@RequestParam String data) throws Exception {
    if (data != null && !data.isEmpty()) {
      InputStream inputStream = new ByteArrayInputStream(Base64.getDecoder().decode(data));
      ObjectInputStream objectInputStream = new ObjectInputStream(inputStream) {
        @Override
        protected Class<?> resolveClass(java.io.ObjectStreamClass desc) throws java.io.IOException, ClassNotFoundException {
          Class<?> clazz = super.resolveClass(desc);
          if (clazz == io.mend.remediation.mendjavavul.cwe502.User.class) {
            return clazz;
          }
          throw new java.io.InvalidClassException("Unauthorized deserialization attempt for class: " + clazz.getName());
        }
      };
      User user = (User) objectInputStream.readObject();
      return user.toString();
    } else {
      return "No valid data provided";
    }
  }
}
