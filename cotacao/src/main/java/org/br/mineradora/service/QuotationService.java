package org.br.mineradora.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.resource.spi.ConfigProperty;
import org.br.mineradora.client.CurrencyPriceClient;
import org.br.mineradora.dto.CurrencyPriceDTO;
import org.br.mineradora.dto.QuotationDTO;
import org.br.mineradora.entity.QuotationEntity;
import org.br.mineradora.message.KafkaEvents;
import org.br.mineradora.repository.QuotationRepository;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;


@ApplicationScoped
public class QuotationService {

    @Inject
    @RestClient
    CurrencyPriceClient currencyPriceClient;

    @Inject
    QuotationRepository quotationRepository;

    @Inject
    KafkaEvents kafkaEvents;


    public void getCurrencyPrice() {

        CurrencyPriceDTO currencyPriceInfo = currencyPriceClient.getPriceByPair("USD-BRL");
        //CurrencyPriceDTO currencyPriceInfo = currencyPriceClient.getPriceByPair();

            System.out.println("Currency: " + currencyPriceInfo.getUsdbrl());



       if (updateCurrencyInfoPrice(currencyPriceInfo)) {
            kafkaEvents.sendNewKafkaEvent(new QuotationDTO.Builder().setCurrencyPrice(new BigDecimal(currencyPriceInfo.getUsdbrl().getBid()))
            .setDate(new Date())
            .build());
        }
    }

    private boolean updateCurrencyInfoPrice(final CurrencyPriceDTO currencyPriceInfo) {

        BigDecimal currentPrice = new BigDecimal(currencyPriceInfo.getUsdbrl().getBid());
        AtomicBoolean updatePrice = new AtomicBoolean(false);

        List<QuotationEntity> quotationList = quotationRepository.findAll().list();

        if (quotationList.isEmpty()) {

            saveQuotation(currencyPriceInfo);
            updatePrice.set(true);
        } else {
            QuotationEntity lasDollarPrice = quotationList.get(quotationList.size() - 1);

            if (currentPrice.setScale(2, RoundingMode.HALF_EVEN).floatValue() > lasDollarPrice.getCurrencyPrice().floatValue()) {
                updatePrice.set(true);
                saveQuotation(currencyPriceInfo);
            }
        }

        return updatePrice.get();
    }

    private void saveQuotation(final CurrencyPriceDTO currencyPriceInfo) {

        QuotationEntity quotationEntity = new QuotationEntity();

        quotationEntity.setDate(new Date());
        quotationEntity.setCurrencyPrice(new BigDecimal(currencyPriceInfo.getUsdbrl().getBid()));
        quotationEntity.setPctChange(currencyPriceInfo.getUsdbrl().getPctChange());
        quotationEntity.setPair("USD-BRL");

        quotationRepository.persist(quotationEntity);
    }
}
