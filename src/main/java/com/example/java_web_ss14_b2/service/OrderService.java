package com.example.java_web_ss14_b2.service;

import com.example.java_web_ss14_b2.entity.Order;
import com.example.java_web_ss14_b2.entity.Product;
import com.example.java_web_ss14_b2.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class OrderService {
    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại");
            }
            if (order.getProductId() == null) {
                throw new Exception("Order không có productId");
            }
            order.setStatus("CANCELLED");
            session.update(order);
            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại");
            }
            product.setStock(product.getStock() + order.getQuantity());
            session.update(product);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}