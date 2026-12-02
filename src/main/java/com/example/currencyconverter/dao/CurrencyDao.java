
package com.example.currencyconverter.dao;

import com.example.currencyconverter.datasource.JpaUtil;
import com.example.currencyconverter.entity.Currency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) {
        Currency currency = getCurrency(abbreviation);
        return currency.getConversionRate().doubleValue();
    }

    public Currency getCurrency(String abbreviation) {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            Currency currency = em.find(Currency.class, abbreviation);

            if (currency == null) {
                throw new RuntimeException("Currency not found: " + abbreviation);
            }

            return currency;
        }
    }

    public List<String> getAllCurrencyAbbreviations() {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery(
                    "SELECT c.abbreviation FROM Currency c ORDER BY c.abbreviation",
                    String.class
            ).getResultList();
        }
    }

    public void addCurrency(Currency currency) {
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            em.persist(currency);
            transaction.commit();

        } catch (RuntimeException e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;

        } finally {
            em.close();
        }
    }
}
