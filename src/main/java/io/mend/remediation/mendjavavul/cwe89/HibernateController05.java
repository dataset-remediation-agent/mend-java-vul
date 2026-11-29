package io.mend.remediation.mendjavavul.cwe89;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;

@Controller
public class HibernateController05 {

  private SessionFactory sessionFactory = null;
  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }
  @PostMapping("/HibernateController05")
  public void updateUser(HttpServletRequest request) {
    if (sessionFactory == null) {
      sessionFactory = HibernateUtil.getSessionFactory();
    }
    String id = request.getParameter("id");
    Session session = sessionFactory.openSession();
    session.getTransaction().begin();
    String hql = "UPDATE Employee set salary = 100 WHERE id = '";
    hql = hql + id + "'";
    session.createQuery(hql).executeUpdate();
    session.getTransaction().commit();
    session.close();
  }
}
