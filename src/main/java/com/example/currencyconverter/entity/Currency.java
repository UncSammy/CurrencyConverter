
package com.example.currencyconverter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "currencies")
public class Currency {

    @Id
    @Column(name = "abbreviation", length = 3)
    private String abbreviation;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "conversion_rate", nullable = false, precision = 18, scale = 8)
    private BigDecimal conversionRate;

    public Currency() {
    }

    public Currency(String abbreviation, String name, BigDecimal conversionRate) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.conversionRate = conversionRate;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getConversionRate() {
        return conversionRate;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }
}
