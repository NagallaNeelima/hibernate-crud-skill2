package com.hiber;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.hiber.entity.Product;
import com.hiber.utils.HibernameUtils;

public class HCQLExample {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Session session = HibernameUtils.getSessionFactory().openSession();
    
    CriteriaBuilder cb = session.getCriteriaBuilder();
    CriteriaQuery<Product> cq = cb.createQuery(Product.class);
    Root<Product> root = cq.from(Product.class);

    cq.select(root);
    List<Product> plist = session.createQuery(cq).getResultList();
    for(Product p: plist) {
      System.out.println(p);
    }

    
    CriteriaQuery<Double> dquery = cb.createQuery(Double.class);
    Root<Product> r = dquery.from(Product.class);
    dquery.select(cb.avg(r.get("price")));
    Double result = session.createQuery(dquery).getSingleResult();
    System.out.println("Average Product Price: "+result);
    

    CriteriaQuery<Product> pq = cb.createQuery(Product.class);
    Root<Product> r1 = pq.from(Product.class);
    pq.where(cb.between(r1.get("price"), 1000, 10000));
    List<Product> pqlist = session.createQuery(pq).getResultList();
    for(Product p: pqlist) {
      System.out.println(p);
    }
   
    pq.where(cb.gt(r1.get("price"), 1000));
    List<Product> glist = session.createQuery(pq).getResultList();
    for(Product p : glist) {
      System.out.println(p);
    }
  
    pq.orderBy(cb.asc(r1.get("pid")));
    List<Product> olist = session.createQuery(pq).getResultList();
    for(Product p : olist) {
      System.out.println(p);
    }
  }
  //where products whose price between 10000 and 20000

}