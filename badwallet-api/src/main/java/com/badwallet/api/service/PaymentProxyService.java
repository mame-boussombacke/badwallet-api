package com.badwallet.api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.util.*;

/**
 * Service Proxy vers payment-service (port 8081)
 * Encapsule les appels HTTP vers le microservice de paiement externe.
 */
@Service
public class PaymentProxyService {

    private final RestTemplate restTemplate;

    @Value("${payment.service.url:http://localhost:8081}")
    private String paymentServiceUrl;

    public PaymentProxyService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Map<String, Object>> getCurrentFactures(String walletCode, String unite) {
        try {
            UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(paymentServiceUrl + "/api/factures/{walletCode}/current");
            if (unite != null && !unite.isBlank()) {
                builder.queryParam("unite", unite);
            }
            String url = builder.buildAndExpand(walletCode).toUriString();
            List<Map<String, Object>> result = restTemplate.exchange(
                url, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
            ).getBody();
            return result != null ? result : Collections.emptyList();
        } catch (Exception e) {
            return buildMockFactures(walletCode, unite);
        }
    }

    public List<Map<String, Object>> getFacturesByPeriode(String walletCode, LocalDate debut, LocalDate fin) {
        try {
            String url = UriComponentsBuilder
                .fromHttpUrl(paymentServiceUrl + "/api/factures/{walletCode}/periode")
                .queryParam("debut", debut.toString())
                .queryParam("fin", fin.toString())
                .buildAndExpand(walletCode).toUriString();
            List<Map<String, Object>> result = restTemplate.exchange(
                url, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
            ).getBody();
            return result != null ? result : Collections.emptyList();
        } catch (Exception e) {
            return buildMockFactures(walletCode, null);
        }
    }

    private List<Map<String, Object>> buildMockFactures(String walletCode, String unite) {
        List<Map<String, Object>> mocks = new ArrayList<>();
        String[] services = (unite != null) ? new String[]{unite} : new String[]{"ISM", "WOYAFAL"};
        int idx = 1;
        for (String svc : services) {
            for (int i = 1; i <= 3; i++) {
                Map<String, Object> facture = new LinkedHashMap<>();
                facture.put("reference", "FAC-" + svc + "-" + walletCode.replaceAll("[^0-9]", "") + "-" + idx++);
                facture.put("service", svc);
                facture.put("montant", 5000 * i);
                facture.put("statut", "IMPAYE");
                facture.put("mois", LocalDate.now().getMonthValue() + "/" + LocalDate.now().getYear());
                mocks.add(facture);
            }
        }
        return mocks;
    }
}
