public class MovieTes {
    public static void main(String[] args) {
        Movie Titanic  = new Movie();
        Titanic.print();

        Movie Avatar = new Movie(23,"Avatar","Ezar","Action",60);
        Avatar.print();

            Movie Jumbo = new Movie();
            Jumbo.setID(100);
            Jumbo.setTitle("Jumbo");
            Jumbo.setDirector("Putran");
            Jumbo.setGenre("Horror");
            Jumbo.setDuration(120);
            Jumbo.print();
    }
    
}