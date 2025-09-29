package io.reflectoring.Expotiflix.service;

import io.reflectoring.Expotiflix.model.playlist.PlaylistDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SpotifyPlaylistService {

    @Value("${spotify.api.url}")
    private String baseApiUrl;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    public SpotifyPlaylistService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    public PlaylistDTO getPlaylist(String authorizationHeader, String playlistid) {
        return webClient.get()
                .uri("playlists/{playlistid}", playlistid)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(PlaylistDTO.class)
                .block();
    }

    public boolean[] checkIfIFollowPlaylist(String authorizationHeader, String playlistId) {
        return webClient.get()
                .uri("playlists/{playlistId}/followers/contains", playlistId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(boolean[].class)
                .block();
    }
}
