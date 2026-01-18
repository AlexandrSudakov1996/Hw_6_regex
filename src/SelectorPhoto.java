import java.util.Arrays;
import java.util.regex.Pattern;

public class SelectorPhoto {

    public static String[] selectPictures(String[] pictures, String regExp) {
        Pattern pattern = Pattern.compile(regExp);

        return Arrays.stream(pictures)
                .filter(p -> pattern.matcher(p).find())
                .toArray(String[]::new);
    }
}