package io.mend.remediation.mendjavavul.mocks;

import org.slf4j.Logger;
import org.slf4j.Marker;

public class MockLogger implements Logger {
  
  private StringBuilder log = new StringBuilder();

  public String getLogMessage() {
    return log.toString();
  }
  
  @Override
  public String getName() {
    return null;
  }

  @Override
  public boolean isTraceEnabled() {
    return false;
  }

  @Override
  public void trace(String s) {
    log.append(s);
  }

  @Override
  public void trace(String s, Object o) {
    log.append(s);
  }

  @Override
  public void trace(String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void trace(String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void trace(String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isTraceEnabled(Marker marker) {
    return false;
  }

  @Override
  public void trace(Marker marker, String s) {
    log.append(s);
  }

  @Override
  public void trace(Marker marker, String s, Object o) {
    log.append(s);
  }

  @Override
  public void trace(Marker marker, String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void trace(Marker marker, String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void trace(Marker marker, String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isDebugEnabled() {
    return true;
  }

  @Override
  public void debug(String s) {
    log.append(s);
  }

  @Override
  public void debug(String s, Object o) {
    log.append(s);
  }

  @Override
  public void debug(String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void debug(String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void debug(String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isDebugEnabled(Marker marker) {
    return false;
  }

  @Override
  public void debug(Marker marker, String s) {
    log.append(s);
  }

  @Override
  public void debug(Marker marker, String s, Object o) {
    log.append(s);
  }

  @Override
  public void debug(Marker marker, String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void debug(Marker marker, String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void debug(Marker marker, String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isInfoEnabled() {
    return true;
  }

  @Override
  public void info(String s) {
    log.append(s);
  }

  @Override
  public void info(String s, Object o) {
    log.append(s);
  }

  @Override
  public void info(String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void info(String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void info(String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isInfoEnabled(Marker marker) {
    return false;
  }

  @Override
  public void info(Marker marker, String s) {
    log.append(s);
  }

  @Override
  public void info(Marker marker, String s, Object o) {
    log.append(s);
  }

  @Override
  public void info(Marker marker, String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void info(Marker marker, String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void info(Marker marker, String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isWarnEnabled() {
    return false;
  }

  @Override
  public void warn(String s) {
    log.append(s);
  }

  @Override
  public void warn(String s, Object o) {
    log.append(s);
  }

  @Override
  public void warn(String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void warn(String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void warn(String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isWarnEnabled(Marker marker) {
    return false;
  }

  @Override
  public void warn(Marker marker, String s) {
    log.append(s);
  }

  @Override
  public void warn(Marker marker, String s, Object o) {
    log.append(s);
  }

  @Override
  public void warn(Marker marker, String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void warn(Marker marker, String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void warn(Marker marker, String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isErrorEnabled() {
    return false;
  }

  @Override
  public void error(String s) {
    log.append(s);
  }

  @Override
  public void error(String s, Object o) {
    log.append(s);
  }

  @Override
  public void error(String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void error(String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void error(String s, Throwable throwable) {
    log.append(s);
  }

  @Override
  public boolean isErrorEnabled(Marker marker) {
    return false;
  }

  @Override
  public void error(Marker marker, String s) {
    log.append(s);
  }

  @Override
  public void error(Marker marker, String s, Object o) {
    log.append(s);
  }

  @Override
  public void error(Marker marker, String s, Object o, Object o1) {
    log.append(s);
  }

  @Override
  public void error(Marker marker, String s, Object... objects) {
    log.append(s);
  }

  @Override
  public void error(Marker marker, String s, Throwable throwable) {
    log.append(s);
  }
}
