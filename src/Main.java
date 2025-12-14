public class Main {
    public static void main(String[] args) {

        Film film1 = new Film("Avatar 3", "Sci-fi", 190, 2025, 2400);
        Film film2 = new Film("The Batman: Part II", "Action", 175, 2025, 2400);
        Film film3 = new Film("M3GAN 2.0", "Horror", 118, 2025, 2400);
        Film film4 = new Film("How to Train Your Dragon", "Fantasy", 150, 2025, 2400);

        Viewer viewer1 = new Viewer("Jenny", 18, true);
        Viewer viewer2 = new Viewer("Alan", 19, false);
        Viewer viewer3 = new Viewer("Lily", 20, false);

        Cinema cinema = new Cinema("Kinopark");

        cinema.addFilm(film1);
        cinema.addFilm(film2);
        cinema.addFilm(film3);
        cinema.addFilm(film4);

        viewer1.printViewer();
        viewer2.printViewer();
        viewer3.printViewer();

        cinema.printCinema();

        if (film1.getDuration() > film2.getDuration()) {
            System.out.println(film1.getTitle() + " is longer than " + film2.getTitle());
        } else {
            System.out.println(film2.getTitle() + " is longer than " + film1.getTitle());
        }

        if (viewer1.getAge() == viewer2.getAge()) {
            System.out.println(viewer1.getName() + " and " + viewer2.getName() + " are the same age.");
        } else {
            System.out.println(viewer1.getName() + " and " + viewer2.getName() + " have different ages.");
        }
    }
}
