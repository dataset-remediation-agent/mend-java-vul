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
        // For safety, do not perform native Java deserialization on untrusted input.
        // Expect data in the format "username:email" after Base64 decoding.
        byte[] decoded = Base64.getDecoder().decode(data);
        String decodedString = new String(decoded);
        int separatorIndex = decodedString.indexOf(':');
        if (separatorIndex == -1) {
          return "No valid data provided";
        }
        String username = decodedString.substring(0, separatorIndex);
        String email = decodedString.substring(separatorIndex + 1);
        User user = new User(username, email);
        return user.toString();
      } else {
        return "No valid data provided";
      }
    } catch (Exception e) {
      return "Error during deserialization: " + e.getMessage();
    }
  }
}
