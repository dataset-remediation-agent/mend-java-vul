package io.mend.remediation.mendjavavul.cwe89;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;

@Controller
public class HibernateController04 {

  private SessionFactory sessionFactory = null;
  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  @PostMapping("/HibernateController04")
  public void updateUser(HttpServletRequest request) {
    if (sessionFactory == null) {
      sessionFactory = HibernateUtil.getSessionFactory();
    }
    String id = request.getParameter("id");
    String name = request.getParameter("name");
    Session session = sessionFactory.openSession();
    session.getTransaction().begin();
    String hql = "UPDATE Employee set salary = 100 WHERE id = :id AND name = :name";
    innerUpdate(session, hql, id, name);
  }

  public void innerUpdate(Session session, String hqlQuery, String id, String name) {
    session.createQuery(hqlQuery)
        .setParameter("id", id)
        .setParameter("name", name)
        .executeUpdate();
    session.getTransaction().commit();
    session.close();
  }
}
