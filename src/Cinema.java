import java.util.ArrayList;

public class Cinema {
    private String name;
    private ArrayList<Film> films;

    public Cinema(String name) {
        this.name = name;
        this.films = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public ArrayList<Film> getFilms() {
        return films;
    }

    public void printCinema() {
        System.out.println("Cinema: " + name);
        System.out.println("Now showing:");
        for (Film f : films) {
            f.printFilm();
        }
    }
}
