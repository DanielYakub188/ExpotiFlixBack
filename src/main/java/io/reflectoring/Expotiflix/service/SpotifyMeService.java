package io.reflectoring.Expotiflix.service;

import io.reflectoring.Expotiflix.model.artist.ArtistsResponseDTO;
import io.reflectoring.Expotiflix.model.generic.TopItemsResponseDTO;
import io.reflectoring.Expotiflix.model.playlist.PlaylistResponseDTO;
import io.reflectoring.Expotiflix.model.track.SavedTracksResponse;
import io.reflectoring.Expotiflix.model.user.SpotifyProfileDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.ResolvableType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service // Indica que esta clase es un servicio y puede ser inyectada con @Autowired
public class SpotifyMeService {

    @Value("${spotify.api.url}")
    private String baseApiUrl;

    private WebClient webClient;
    private final WebClient.Builder webClientBuilder;

    public SpotifyMeService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @PostConstruct
    public void init() {
        this.webClient = webClientBuilder
                .baseUrl(baseApiUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // Establecer el límite en 10 MB
                .build();
    }

    //Recoger la información de mi usuario
    public SpotifyProfileDTO getUserInfo(String authorizationHeader) {
        return webClient.get()
                .uri("/me")
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(SpotifyProfileDTO.class)
                .block();
    }

    //Recoger las canciones mas escuchadas
    public <T> TopItemsResponseDTO<T> getTopItems(String authorizationHeader, String type, Class<T> itemType) {
        ParameterizedTypeReference<TopItemsResponseDTO<T>> responseType =
                ParameterizedTypeReference.forType(
                        ResolvableType.forClassWithGenerics(TopItemsResponseDTO.class, itemType).getType()
                );

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("me/top/{type}")
                        .queryParam("limit", 20)
                        .build(type))
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(responseType) // ✅ Ahora se pasa el tipo correcto
                .block();
    }

    //Recoger los artistas que sigo
    public ArtistsResponseDTO getFollowedArtists(String authorizationHeader) {
        //String url = this.baseApiUrl + "me/following?type=artist";
        //ArtistsWrapperDTO.class
        return webClient.get()
                .uri("me/following?type=artist")
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(ArtistsResponseDTO.class)
                .block();
    }

    //Recoger Mis Playlists seguidas
    public PlaylistResponseDTO getFollowedPlaylist(String authorizationHeader) {
        //String url = this.baseApiUrl + "me/playlists";
        return webClient.get()
                .uri("me/playlists")
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(PlaylistResponseDTO.class)
                .block();
    }

    public SavedTracksResponse getFollowedTracks(String authorizationHeader) {
        //String url = this.baseApiUrl + "me/tracks";
        return webClient.get()
                .uri("/me/tracks")
                .header("Authorization", authorizationHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(SavedTracksResponse.class)
                .block();
    }
}