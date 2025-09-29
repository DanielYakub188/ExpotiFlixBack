package io.reflectoring.Expotiflix.model.artist;

import io.reflectoring.Expotiflix.model.generic.ExternalUrlsDTO;
import io.reflectoring.Expotiflix.model.generic.FollowersDTO;
import io.reflectoring.Expotiflix.model.generic.ImageDTO;
import lombok.Data;

import java.util.List;

@Data
public class ArtistDTO {
    private String id;
    private String name;
    private String href;
    private String type;
    private String uri;
    private int popularity;
    private List<String> genres;

    private ExternalUrlsDTO external_urls;
    private FollowersDTO followers;
    private List<ImageDTO> images;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public ExternalUrlsDTO getExternal_urls() {
        return external_urls;
    }

    public void setExternal_urls(ExternalUrlsDTO external_urls) {
        this.external_urls = external_urls;
    }

    public FollowersDTO getFollowers() {
        return followers;
    }

    public void setFollowers(FollowersDTO followers) {
        this.followers = followers;
    }

    public List<ImageDTO> getImages() {
        return images;
    }

    public void setImages(List<ImageDTO> images) {
        this.images = images;
    }
}
