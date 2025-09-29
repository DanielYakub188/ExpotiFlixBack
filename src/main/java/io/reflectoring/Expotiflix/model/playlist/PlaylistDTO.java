package io.reflectoring.Expotiflix.model.playlist;

import io.reflectoring.Expotiflix.model.generic.ExternalUrlsDTO;
import io.reflectoring.Expotiflix.model.generic.ImageDTO;
import io.reflectoring.Expotiflix.model.track.TracksInfoDTO;
import lombok.Data;

import java.util.List;

@Data
public class PlaylistDTO {
    private boolean collaborative;
    private String description;
    private ExternalUrlsDTO external_urls;
    private String href;
    private String id;
    private String name;
    private String snapshot_id;
    private boolean isPublic;
    private String primary_color;
    private String type;
    private String uri;
    private OwnerDTO owner;
    private TracksInfoDTO tracks;
    private List<ImageDTO> images;

    public boolean isCollaborative() {
        return collaborative;
    }

    public void setCollaborative(boolean collaborative) {
        this.collaborative = collaborative;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ExternalUrlsDTO getExternal_urls() {
        return external_urls;
    }

    public void setExternal_urls(ExternalUrlsDTO external_urls) {
        this.external_urls = external_urls;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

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

    public String getSnapshot_id() {
        return snapshot_id;
    }

    public void setSnapshot_id(String snapshot_id) {
        this.snapshot_id = snapshot_id;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public String getPrimary_color() {
        return primary_color;
    }

    public void setPrimary_color(String primary_color) {
        this.primary_color = primary_color;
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

    public OwnerDTO getOwner() {
        return owner;
    }

    public void setOwner(OwnerDTO owner) {
        this.owner = owner;
    }

    public TracksInfoDTO getTracks() {
        return tracks;
    }

    public void setTracks(TracksInfoDTO tracks) {
        this.tracks = tracks;
    }

    public List<ImageDTO> getImages() {
        return images;
    }

    public void setImages(List<ImageDTO> images) {
        this.images = images;
    }
}
