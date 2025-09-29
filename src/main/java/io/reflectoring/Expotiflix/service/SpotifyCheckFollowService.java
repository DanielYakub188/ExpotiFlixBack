package io.reflectoring.Expotiflix.service;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SpotifyCheckFollowService {
    //Import de la base URL
    @Value("${spotify.api.url}")
    private String baseApiUrl;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    public SpotifyCheckFollowService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    public boolean[] checkIfTracksAreSaved(String authorizationHeader, String ids) {
        //String url = this.baseApiUrl + "me/tracks/contains?ids=" + ids;
        return webClient.get()
                .uri("me/tracks/contains?ids={ids}", ids)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(boolean[].class)
                .block();
    }

    public boolean[] checkIfArtistOrUserAreFollowed(String authorizationHeader, String ids, String type) {
        //String url = this.baseApiUrl + "me/following/contains?type=" + type + "&ids=" + ids;
        return webClient.get()
                .uri("me/following/contains?type={type}&ids={ids}", type, ids)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(boolean[].class)
                .block();


    }

}
