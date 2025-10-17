package org.br.mineradora.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.math.BigDecimal;
import java.util.Date;

@Jacksonized
@Data
@Builder
@AllArgsConstructor
public class QuotationDTO {

    private Date date;
    private BigDecimal currencyPrice;

    private QuotationDTO(Builder builder) {
        this.date = builder.date;
        this.currencyPrice = builder.currencyPrice;
    }

    public static class Builder {
        private Date date;
        private BigDecimal currencyPrice;

        public Builder setDate(Date date) {
            this.date = date;
            return this;
        }

        public Builder setCurrencyPrice(BigDecimal currencyPrice) {
            this.currencyPrice = currencyPrice;
            return this;
        }

        public QuotationDTO build()  {
            return new QuotationDTO(this);
        }

    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BigDecimal getCurrencyPrice() {
        return currencyPrice;
    }

    public void setCurrencyPrice(BigDecimal currencyPrice) {
        this.currencyPrice = currencyPrice;
    }
}
