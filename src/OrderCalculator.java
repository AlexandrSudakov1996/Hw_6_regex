import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OrderCalculator {

    public static int calcOrderTotal(String order) {
        int sum = 0;
        Matcher m = Pattern.compile(":([0-9]+)").matcher(order);
        while (m.find()) {
            sum += Integer.parseInt(m.group(1));
        }
        return sum;
    }
}