
package com.example.currencyconverter.dao;

import com.example.currencyconverter.datasource.JpaUtil;
import com.example.currencyconverter.entity.Currency;
import com.example.currencyconverter.entity.Transaction;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class TransactionDao {

    public void saveTransaction(double amount, String sourceCode, String targetCode) {
        EntityManager em = JpaUtil.getEntityManagerFactory()
                .createEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Currency source = em.find(Currency.class, sourceCode);
            Currency target = em.find(Currency.class, targetCode);

            if (source == null || target == null) {
                throw new IllegalArgumentException("Currency not found.");
            }

            Transaction transaction =
                    new Transaction(amount, source, target);

            em.persist(transaction);

            tx.commit();

        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;

        } finally {
            em.close();
        }
    }
}
