import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SelectorPhotoTest {

    private static final String[] pictures =
            {
                    "Paris\\20140101_090000.jpg",
                    "Paris\\20140201_121005.jpg",
                    "Paris\\20150301_211035.jpg",
                    "Paris\\20150401_110023.gif",
                    "Paris\\20150401_181705.jpg",
                    "Paris\\20150501_231035.gif",
                    "London\\20140205_090000.jpg",
                    "London\\20140205_121005.jpg",
                    "London\\20140601_211035.gif",
                    "London\\20151001_110023.jpg",
                    "London\\20151001_121705.jpg",
                    "London\\20151001_231035.jpg",
                    "Chicago\\20150301_120001.png",
                    "Chicago\\20151111_232000.png"
            };


    @Test
    void testEuropePictures() {
        String regExp = "^(London|Paris)\\\\";
        String[] expected = {
                "Paris\\20140101_090000.jpg",
                "Paris\\20140201_121005.jpg",
                "Paris\\20150301_211035.jpg",
                "Paris\\20150401_110023.gif",
                "Paris\\20150401_181705.jpg",
                "Paris\\20150501_231035.gif",
                "London\\20140205_090000.jpg",
                "London\\20140205_121005.jpg",
                "London\\20140601_211035.gif",
                "London\\20151001_110023.jpg",
                "London\\20151001_121705.jpg",
                "London\\20151001_231035.jpg"
        };
        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }

    @Test
    void testAutumnPictures() {


        String regExp = "\\d{4}(06|10|11)\\d{2}_";

        String[] expected = {
                "London\\20140601_211035.gif",
                "London\\20151001_110023.jpg",
                "London\\20151001_121705.jpg",
                "London\\20151001_231035.jpg",
                "Chicago\\20151111_232000.png"
        };

        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }


    @Test
    void testSpring2015Pictures() {
        String regExp = "2015(03|04|05)";
        String[] expected = {
                "Paris\\20150301_211035.jpg",
                "Paris\\20150401_110023.gif",
                "Paris\\20150401_181705.jpg",
                "Paris\\20150501_231035.gif",
                "Chicago\\20150301_120001.png"
        };
        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }

    @Test
    void testNightPictures() {
        String regExp = "_(18|19|20|21|22|23)\\d{4}\\.";
        String[] expected = {
                "Paris\\20150301_211035.jpg",
                "Paris\\20150401_181705.jpg",
                "Paris\\20150501_231035.gif",
                "London\\20140601_211035.gif",
                "London\\20151001_231035.jpg",
                "Chicago\\20151111_232000.png"
        };
        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }


    @Test
    void testChicagoNightPictures() {
        String regExp = "^Chicago\\\\.*_(18|19|20|21|22|23)\\d{4}\\.";
        String[] expected = {
                "Chicago\\20151111_232000.png"
        };
        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }


    @Test
    void testJpgPngPictures() {
        String regExp = "\\.(jpg|png)$";
        String[] expected = {
                "Paris\\20140101_090000.jpg",
                "Paris\\20140201_121005.jpg",
                "Paris\\20150301_211035.jpg",
                "Paris\\20150401_181705.jpg",
                "London\\20140205_090000.jpg",
                "London\\20140205_121005.jpg",
                "London\\20151001_110023.jpg",
                "London\\20151001_121705.jpg",
                "London\\20151001_231035.jpg",
                "Chicago\\20150301_120001.png",
                "Chicago\\20151111_232000.png"
        };
        assertArrayEquals(expected, SelectorPhoto.selectPictures(pictures, regExp));
    }
}