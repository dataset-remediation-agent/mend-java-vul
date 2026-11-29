package io.mend.remediation.mendjavavul.mocks;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class MockRequestDispatcher implements RequestDispatcher {

  String forwardPath;
  public MockRequestDispatcher(String forwardPath) {
    this.forwardPath = forwardPath;
  }

  @Override
  public void forward(ServletRequest servletRequest, ServletResponse servletResponse)
      throws ServletException, IOException {
    if (servletResponse instanceof MockHttpServletResponse) {
      ((MockHttpServletResponse) servletResponse).sendRedirect(forwardPath);
    }
  }

  @Override
  public void include(ServletRequest servletRequest, ServletResponse servletResponse)
      throws ServletException, IOException {

  }
}
