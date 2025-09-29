package io.reflectoring.Expotiflix.service;

import io.reflectoring.Expotiflix.model.playlist.PlaylistDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SpotifyPlaylistServiceTest {

    // No necesitamos el builder para esta opción, pero lo dejamos mockeado por el constructor
    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private WebClient webClient;

    // USE RAW TYPES para evitar problemas de capture de genéricos
    @Mock
    private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @InjectMocks
    private SpotifyPlaylistService spotifyPlaylistService;

    @Test
    void getPlaylist_returnsPlaylistDTO_usingReflectionToInjectWebClient() {
        // Injectamos el mock webClient directamente (evita init() y mocks del builder)
        ReflectionTestUtils.setField(spotifyPlaylistService, "webClient", webClient);

        String authHeader = "Bearer testtoken";
        String playlistId = "abc123";

        PlaylistDTO mockPlaylist = new PlaylistDTO();
        mockPlaylist.setId(playlistId);
        mockPlaylist.setName("Test Playlist");

        // Cadena de mocking: get() -> uri(...) -> header(...) -> accept(...) -> retrieve() -> bodyToMono(...)
        when(webClient.get()).thenReturn(requestHeadersUriSpec);

        // IMPORTANTE: uri es (String, Object...) -> usar any(Object[].class) para el varargs
        when(requestHeadersUriSpec.uri(eq("playlists/{playlistid}"), any(Object[].class)))
                .thenReturn(requestHeadersSpec);

        // accept(MediaType...) -> usar any(MediaType[].class)
        when(requestHeadersSpec.header(eq("Authorization"), eq(authHeader))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.accept(any(MediaType[].class))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(PlaylistDTO.class)).thenReturn(Mono.just(mockPlaylist));

        // Act
        PlaylistDTO result = spotifyPlaylistService.getPlaylist(authHeader, playlistId);

        // Assert
        assertNotNull(result);
        assertEquals(playlistId, result.getId());
        assertEquals("Test Playlist", result.getName());

        verify(webClient).get();
        verify(requestHeadersUriSpec).uri("playlists/{playlistid}", playlistId);
        verify(requestHeadersSpec).header("Authorization", authHeader);
    }

    @Test
    void checkIfIFollowPlaylist_returnsBooleanArray_usingReflection() {
        ReflectionTestUtils.setField(spotifyPlaylistService, "webClient", webClient);

        String authHeader = "Bearer testtoken";
        String playlistId = "abc123";
        boolean[] mockResponse = new boolean[]{true};

        when(webClient.get()).thenReturn(requestHeadersUriSpec);

        when(requestHeadersUriSpec.uri(eq("playlists/{playlistId}/followers/contains"), any(Object[].class)))
                .thenReturn(requestHeadersSpec);

        when(requestHeadersSpec.header(eq("Authorization"), eq(authHeader))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.accept(any(MediaType[].class))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(boolean[].class)).thenReturn(Mono.just(mockResponse));

        boolean[] result = spotifyPlaylistService.checkIfIFollowPlaylist(authHeader, playlistId);

        assertNotNull(result);
        assertEquals(1, result.length);
        assertTrue(result[0]);
    }
}
