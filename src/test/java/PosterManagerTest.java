import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PosterManagerTest {
    PosterManager films = new PosterManager();

    String film1 = "1";
    String film2 = "2";
    String film3 = "3";
    String film4 = "4";
    String film5 = "5";
    String film6 = "6";
    String film7 = "7";
    String film8 = "8";
    String film9 = "9";
    String film10 = "10";
    String film11 = "11";
    String film12 = "12";
    String film13 = "13";
    String film14 = "14";
    String film15 = "15";
    String film16 = "16";

    @BeforeEach
    public void setup() {
        films.addFilm(film1);
        films.addFilm(film2);
        films.addFilm(film3);
        films.addFilm(film4);
        films.addFilm(film5);
        films.addFilm(film6);
        films.addFilm(film7);
        films.addFilm(film8);
        films.addFilm(film9);
        films.addFilm(film10);
        films.addFilm(film11);
        films.addFilm(film12);
        films.addFilm(film13);
        films.addFilm(film14);
        films.addFilm(film15);
        films.addFilm(film16);
    }



    @Test
    public void shouldAddFilmsAndFindAll() {
        String[] expected = {film1, film2, film3, film4, film5, film6, film7, film8, film9, film10, film11, film12, film13, film14, film15, film16};
        String[] actual = films.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWithDefaultLimit() {
        String[] expected = {film16, film15, film14, film13, film12, film11, film10, film9, film8, film7};
        String[] actual = films.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllWithSetLimit() {
        PosterManager films = new PosterManager (1);

        films.addFilm(film1);
        films.addFilm(film2);
        films.addFilm(film16);

        String[] expected = {film16};
        String[] actual = films.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWithFilmsBelow10() {
        PosterManager films = new PosterManager();

        films.addFilm(film1);
        films.addFilm(film2);
        films.addFilm(film3);
        films.addFilm(film4);

        String[] expected = {film4, film3, film2, film1};
        String[] actual = films.findLast();

        assertArrayEquals(expected, actual);
    }
}