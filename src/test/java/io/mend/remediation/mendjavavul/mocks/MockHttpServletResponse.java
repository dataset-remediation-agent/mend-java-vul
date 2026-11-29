package io.mend.remediation.mendjavavul.mocks;

import java.io.CharArrayWriter;
import java.io.PrintWriter;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

public class MockHttpServletResponse extends HttpServletResponseWrapper {
  private final CharArrayWriter charArrayWriter = new CharArrayWriter();
  private final PrintWriter writer = new PrintWriter(charArrayWriter);

  public MockHttpServletResponse(HttpServletResponse response) {
    super(response);

  }

  @Override
  public PrintWriter getWriter() {
    return writer;
  }

  @Override
  public ServletOutputStream getOutputStream() {
    // This method should return a ServletOutputStream that writes to the same target as the PrintWriter.
    // Implementing a custom ServletOutputStream is more involved and depends on what you're specifically trying to capture.
    // For simplicity, this example does not fully implement getOutputStream.
    throw new UnsupportedOperationException("getOutputStream is not supported in the mock implementation");
  }

  // Call this method to retrieve the data written to the response as a String.
  public String getWrittenData() {
    writer.flush(); // Make sure to flush the writer to write all data to the char array.
    return charArrayWriter.toString();
  }
}
