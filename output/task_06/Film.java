public class Film {
    private String title;
    private String director;
    private String producer;
    private String releaseDate;
    private int runningTimeMinutes;
    private String description;

    public Film(String title, String director, String producer, String releaseDate, int runningTimeMinutes, String description) {
        this.title = title;
        this.director = director;
        this.producer = producer;
        this.releaseDate = releaseDate;
        this.runningTimeMinutes = runningTimeMinutes;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public String getProducer() {
        return producer;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public int getRunningTimeMinutes() {
        return runningTimeMinutes;
    }

    public String getDescription() {
        return description;
    }
}

