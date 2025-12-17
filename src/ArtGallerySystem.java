public class ArtGallerySystem {
    private String artwork;
    private String artist;
    private String artGallery;

    public ArtGallerySystem(String artwork, String artist, String artGallery) {
        this.artwork = artwork;
        this.artist = artist;
        this.artGallery = artGallery;
    }
    public String getArtwork() {
        return artwork;
    }
    public void setArtwork(String artwork) {
        this.artwork = artwork;
    }
    public String getArtist(){
        return artist;
    }
    public void setArtist(String artist){
        this.artist = artist;
    }
    public String getArtGallery() {
        return artGallery;
    }
    public void setArtGallery () {
        this.artGallery = artGallery;
    }

    public void disInf () {
        System.out.println ("Artwork:" + artwork);
        System.out.println ("Artist:" + artist);
        System.out.println ("Art Gallery:" + artGallery);
    }
}
