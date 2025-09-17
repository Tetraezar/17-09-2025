public class Movie {
    int ID;
    String Title;
    String Director;
    String Genre;
    int Duration;

    //Constructor
    public Movie () {
        ID = 1;
        Title = "Titanic";
        Director = "Tetra";
        Genre = "Comedy";
        Duration = 50;
    }

        //Constructor Parameter
        public Movie (int I, String T, String D, String G, int Du) {
        ID = I;
        Title = T;
        Director = D;
        Genre = G;
        Duration = Du;
        
        }

    public int getID () {
        return ID;
    }

            public void setID(int ID) {
                this.ID = ID;
            }


    public String getTitle() {
        return Title;
    }

            public void setTitle(String Title) {
            this.Title = Title;
            }

    public String getDirector () {
        return Director;
    }

            public void setDirector(String Director) {
                this.Director = Director;
            }

    public String getGenre () {
        return Genre;
    }

            public void setGenre(String Genre) {
                this.Genre = Genre;
            }

    public int getDuration() {
        return Duration;

    }

            public void setDuration(int Duration) {
                this.Duration = Duration;
            }

        
        

    //Method Print
    public void print () {
        System.out.println("ID : " + ID);
        System.out.println("Title : " + Title);
        System.out.println("Director : " + Director);
        System.out.println("Genre : " + Genre);
        System.out.println("Duration : " + Duration);
    }
    
}

