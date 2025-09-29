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
public class SpotifyDeleteService {

    //Import de la base URL
    @Value("${spotify.api.url}")
    private String baseApiUrl;

    @Autowired
    private final RestTemplate restTemplate;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    @Autowired
    public SpotifyDeleteService(
            RestTemplate restTemplate,
            WebClient.Builder webClientBuilder
    ) {
        //RestTemplate
        this.restTemplate = restTemplate;
        //WebClient
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    public void deleteSavedTracks(String authorizationHeader, String ids) {
        webClient.delete()
                .uri(uriBuilder -> uriBuilder
                        .path("/me/tracks")
                        .queryParam("ids", ids)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void unfollowEntity(String authorizationHeader, String ids, String type) {
        switch (type) {
            case "tracks":
            case "albums":
                webClient.delete()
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
                webClient.delete()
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
                webClient.delete()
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

    public void unfollowArtistOrUser(String authorizationHeader, String ids, String type) {
        String url = this.baseApiUrl + "me/following?type=" + type + "&ids=" + ids;
        webClient.delete()
                .uri(uriBuilder -> uriBuilder
                        .path("/me/tracks")
                        .queryParam("ids", ids)
                        .build()
                )
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toBodilessEntity()
                .block();
    }


}
