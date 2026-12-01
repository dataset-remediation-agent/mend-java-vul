package io.mend.remediation.mendjavavul.cwe89;

import javax.servlet.http.HttpServletRequest;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HibernateController06 {

  private SessionFactory sessionFactory = null;
  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }
  @PostMapping("/HibernateController06")
  public void updateUser(HttpServletRequest request) {
    if (sessionFactory == null) {
      sessionFactory = HibernateUtil.getSessionFactory();
    }
    String id = request.getParameter("id");
    Session session = sessionFactory.openSession();
    session.getTransaction().begin();
    String hql = "UPDATE Employee set salary = 100 WHERE id = :id";
    session.createQuery(hql).setParameter("id", id).executeUpdate();
    session.getTransaction().commit();
    session.close();
  }
}
