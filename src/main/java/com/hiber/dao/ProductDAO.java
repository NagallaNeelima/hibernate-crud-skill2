package com.hiber.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hiber.entity.Product;
import com.hiber.utils.HibernameUtils;

public class ProductDAO {

  //Create the Record
  public void saveProduct(Product p) {
    try(Session session = HibernameUtils.getSessionFactory().openSession()){
      
      Transaction tx = session.beginTransaction();
      session.save(p);
      tx.commit();
      
    }
  } 
  //Reading all the Products
  public List<Product> getProducts(){
    try(Session session = HibernameUtils.getSessionFactory().openSession()){
      return session.createQuery("FROM Product", Product.class).list();
    }
  }
  // Get the Record by ProductID
  public Product getByProductId(Long pid) {
    try(Session session = HibernameUtils.getSessionFactory().openSession()){
      return session.get(Product.class, pid);
    }
  }
//update the Record
  public boolean updateProduct(Product p) {
    Transaction tx = null;
    try(Session session = HibernameUtils.getSessionFactory().openSession()){
      tx = session.beginTransaction();
      session.merge(p);
      tx.commit();
      return true;
    }catch(Exception e){
      if( tx != null)
        tx.rollback();
      e.printStackTrace();
      return false;
    }
  }
  //Delete the Record
  public boolean deleteProduct(Long pid) {
    Transaction tx = null;
    try(Session session = HibernameUtils.getSessionFactory().openSession()){
      tx = session.beginTransaction();
      session.delete(getByProductId(pid));
      tx.commit();
      return true;
    }catch(Exception e) {
      if(tx != null)
        tx.rollback();
      e.printStackTrace();
      return false;
    }
  }
}