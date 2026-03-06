package com.hiber;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.hiber.dao.ProductDAO;
import com.hiber.entity.Product;
import com.hiber.utils.HibernameUtils;

public class HQLApp {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    SessionFactory sf = HibernameUtils.getSessionFactory();
    Session session = sf.openSession();
    ProductDAO pdao = new ProductDAO();
//    Product p1 = new Product();
//    Product p2 = new Product();
//    Product p3 = new Product();
//    Product p4 = new Product();
//
//    p1.setPid(1008L);
//    p1.setPname("Ram");
//    p1.setQty(250);
//    p1.setPrice(1568.00);
//    
//    p2.setPid(1009L);
//    p2.setPname("SMPS");
//    p2.setQty(125);
//    p2.setPrice(2575.00);
//    
//    p3.setPid(1010L);
//    p3.setPname("USBBus");
//    p3.setQty(455);
//    p3.setPrice(125.85);
//    
//    p4.setPid(1011L);
//    p4.setPname("HDD");
//    p4.setQty(75);
//    p4.setPrice(6589.85);
//    
//    pdao.saveProduct(p1);
//    pdao.saveProduct(p2);
//    pdao.saveProduct(p3);
//    pdao.saveProduct(p4);
    
    String q = "FROM Product";
//    @SuppressWarnings({ "unchecked", "deprecation" })
    Query<Product> q1 =  session.createQuery(q);
//    @SuppressWarnings("deprecation")
    List<Product> plist = q1.list();
    for(Product p : plist) {
      System.out.println(p);
    }
    
    String qr = "FROM Product p1 WHERE p1.pid= ?0";
    Query  qt  = session.createQuery(qr);
    qt.setParameter(0, 1010L);
    List<Product> plist1 = qt.list();
    for(Product p : plist1) {
      System.out.println(p);
    }
    
    String qr1  = "FROM Product p1 WHERE p1.pid = :id";
    Query qt1 = session.createQuery(qr1);
    qt1.setParameter("id",1011L);
    List<Product> plist2 = qt1.list();
    for(Product p : plist2) {
      System.out.println(p);
    }
    String qr2 = "FROM Product p2 ORDER BY p2.pname ASC";
    Query qt2 = session.createQuery(qr2);
    List<Product> plist3 = qt2.list();
    for(Product p : plist3) {
      System.out.println(p);
    }
    String qr3  = "SELECT count(p3) FROM Product p3";
    Query qt3 = session.createQuery(qr3);
    List<Product> plist4 = qt3.list();
      System.out.println(plist4);
    
    
    String qr4 = "SELECT max(p4.qty) FROM Product p4";
    Query qt4 = session.createQuery(qr4);
    List<Product> plist5 = qt4.list();
      System.out.println(plist5);
    String qr5  = "FROM Product p5 WHERE p5.price > :price";
    
    Query qt5 = session.createQuery(qr5);
    qt5.setParameter("price", 10000.00);
    List<Product> plist6 = qt5.list();
    for(Product p : plist6) {
      System.out.println(p);
    }
  }

}