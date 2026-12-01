package io.mend.remediation.mendjavavul.cwe89;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;

@Controller
public class HibernateController07 {

  private SessionFactory sessionFactory = null;
  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  @PostMapping("/HibernateController07")
  public void updateUser(HttpServletRequest request) {
    if (sessionFactory == null) {
      sessionFactory = HibernateUtil.getSessionFactory();
    }
    String id = request.getParameter("id");
    Session session = sessionFactory.openSession();
    session.getTransaction().begin();
    String hql = "UPDATE Employee set salary = 100 WHERE id = :id";
    session.createSQLQuery(hql).setParameter("id", getExtendedID(id)).executeUpdate();
    session.getTransaction().commit();
    session.close();
  }

  private String getExtendedID(String id) {
    return id + "0000";
  }
}
