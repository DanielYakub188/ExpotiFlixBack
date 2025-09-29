package io.reflectoring.Expotiflix.service;

import io.reflectoring.Expotiflix.model.album.AlbumResponseDTO;
import io.reflectoring.Expotiflix.model.artist.ArtistDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SpotifyArtistService {

    @Value("${spotify.api.url}")
    private String baseApiUrl;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    public SpotifyArtistService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder.baseUrl(baseApiUrl).build();
    }

    public ArtistDTO getArtistInfo(String authorizationHeader, String artistId) {
        return webClient.get()
                .uri("artists/{artistId}", artistId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(ArtistDTO.class)
                .block();
    }

    public String getTopTracksJson(String authorizationHeader, String artistId) {
        return webClient.get()
                .uri("artists/{artistId}/top-tracks?market=ES", artistId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public AlbumResponseDTO getArtistAlbums(String authorizationHeader, String artistId) {
        return webClient.get()
                .uri("artists/{artistId}//albums?include_groups=album,single,appears_on,compilation&market=ES&limit=15", artistId)
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(AlbumResponseDTO.class)
                .block();
    }
}
