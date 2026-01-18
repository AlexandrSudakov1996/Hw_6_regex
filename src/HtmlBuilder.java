public class HtmlBuilder {

    public static String buildList(String[] items) {
        StringBuilder sb = new StringBuilder("<ul>\n");
        for (String item : items) {
            sb.append("<li>").append(item).append("</li>\n");
        }
        sb.append("</ul>");
        return sb.toString();
    }
}