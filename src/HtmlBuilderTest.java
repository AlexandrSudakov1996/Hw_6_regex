import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HtmlBuilderTest {

    @Test
    void testBuildList() {
        String[] items = {"milk", "butter", "bread"};

        String expected =
                "<ul>\n" +
                        "<li>milk</li>\n" +
                        "<li>butter</li>\n" +
                        "<li>bread</li>\n" +
                        "</ul>";

        String actual = HtmlBuilder.buildList(items);

        assertEquals(expected, actual);
    }

    @Test
    void testEmptyList() {
        String[] items = {};

        String expected =
                "<ul>\n" +
                        "</ul>";

        String actual = HtmlBuilder.buildList(items);

        assertEquals(expected, actual);
    }

    @Test
    void testSingleItem() {
        String[] items = {"coffee"};

        String expected =
                "<ul>\n" +
                        "<li>coffee</li>\n" +
                        "</ul>";

        String actual = HtmlBuilder.buildList(items);

        assertEquals(expected, actual);
    }
}