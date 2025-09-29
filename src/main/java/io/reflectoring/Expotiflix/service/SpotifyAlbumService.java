package io.reflectoring.Expotiflix.service;

import io.reflectoring.Expotiflix.model.album.AlbumInfo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SpotifyAlbumService {

    @Value("${spotify.api.url}")
    private String baseApiUrl;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    public SpotifyAlbumService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    public AlbumInfo getAlbumInfo(String authorizationHeader, String albumId) {
        return webClient.get()
                .uri("albums/{albumId}", albumId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(AlbumInfo.class)
                .block(); // bloquea para devolver un objeto sincrónico
    }

    public boolean isAlbumFollowed(String authorizationHeader, String albumId) {
        Boolean[] response = webClient.get()
                .uri("me/albums/contains?ids={albumId}", albumId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Boolean[].class)
                .block();

        return response != null && response.length > 0 && response[0];
    }
}
