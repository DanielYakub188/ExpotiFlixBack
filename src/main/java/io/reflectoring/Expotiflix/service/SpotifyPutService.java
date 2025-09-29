package io.reflectoring.Expotiflix.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SpotifyPutService {
    //Import de la base URL
    @Value("${spotify.api.url}")
    private String baseApiUrl;

    @Autowired
    private final RestTemplate restTemplate;


    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;


    @Autowired
    public SpotifyPutService(
            RestTemplate restTemplate, WebClient.Builder webClientBuilder
    ) {
        //RestTemplate
        this.restTemplate = restTemplate;
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    public void saveTracks(String authorizationHeader, String ids) {
        String url = this.baseApiUrl + "me/tracks?ids=" + ids;
        webClient.put()
                .uri("me/tracks?ids={ids}", ids)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void followEntity(String authorizationHeader, String ids, String type) {
        switch (type) {
            case "tracks":
            case "albums":
                webClient.put()
                        .uri(uriBuilder -> uriBuilder
                                .path("/me/" + type)
                                .queryParam("ids", ids)
                                .build())
                        .header(HttpHeaders.AUTHORIZATION, authorizationHeader)
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toBodilessEntity()
                        .block();
                break;
            case "artist":
            case "user":
                webClient.put()
                        .uri(uriBuilder -> uriBuilder
                                .path("/me/following")
                                .queryParam("type", type)
                                .queryParam("ids", ids)
                                .build())
                        .header(HttpHeaders.AUTHORIZATION, authorizationHeader)
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toBodilessEntity()
                        .block();
                break;
            case "playlists":
                String playlistId = ids.split(",")[0];
                webClient.put()
                        .uri(uriBuilder -> uriBuilder
                                .path("/playlists/" + playlistId + "/followers")
                                .build())
                        .header(HttpHeaders.AUTHORIZATION, authorizationHeader)
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toBodilessEntity()
                        .block();
                break;

            default:
                throw new IllegalArgumentException("Tipo no soportado: " + type);
        }

    }
}
