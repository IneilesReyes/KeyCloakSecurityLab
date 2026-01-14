package com.skistation.reservationms.config;

import com.skistation.reservationms.controller.ReservationController;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OAuth2FeignRequestInterceptor implements RequestInterceptor {

    private final OAuth2AuthorizedClientManager manager;

    public OAuth2FeignRequestInterceptor(OAuth2AuthorizedClientManager manager) {
        this.manager = manager;
    }

    @Override
    public void apply(RequestTemplate template) {
        var client = manager.authorize(
                OAuth2AuthorizeRequest.withClientRegistrationId("ms-reservation")
                        .principal("reservation-service")
                        .build()
        );
        if (client != null && client.getAccessToken() != null) {
            String tokenValue = client.getAccessToken().getTokenValue();
            log.info("Envoi du token OAuth2 au service student : {}", tokenValue.substring(0, 10) + "...");
            template.header("Authorization", "Bearer " + tokenValue);
        }
    }
}