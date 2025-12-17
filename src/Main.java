public class Main {
    public static void main (String[] args){
        ArtGallerySystem system1 = new ArtGallerySystem("Starry Night", "Vincent van Gogh", "Louvre");
        ArtGallerySystem system2 = new ArtGallerySystem("Guernica", "Pablo Picasso", "Modern Art Museum");

        system1.disInf();
        System.out.println();
        system2.disInf();

        System.out.println();
        if (system1.getArtwork().equals(system2.getArtwork())) {
            System.out.println("Both system have the same artwork.");
        } else {
            System.out.println("The artworks are different.");
        }
    }
}