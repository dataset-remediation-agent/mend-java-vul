package io.mend.remediation.mendjavavul.cwe502;

import java.io.InputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;


@RestController
public class DataController01 {
  @GetMapping("/DataController01")
  public String load(@RequestParam String data) throws Exception {
    byte[] decodedData = Base64.getDecoder().decode(data);
    String decodedString = new String(decodedData);
    return decodedString;
  }
}
