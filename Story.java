package MadLibs;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Story {
    private final String title;
    private final String template;
    private final List<String> placeholders;

    public Story(String title, String template){
        this.title = title;
        this.template = template;
        this.placeholders = parsePlaceholders(template);
    }
    public String getTitle(){
        return title;
    }

    public List<String>getPlaceholders(){
        return placeholders;
    }
    public String generateFullStory(List<String> userWords) {
        if (userWords.size() != placeholders.size()) {
            throw new IllegalArgumentException("The number of user words does not match the number of placeholders");
        }

        Pattern p = Pattern.compile("\\[(.*?)]"); // match [anything] non-greedily
        Matcher m = p.matcher(template);
        StringBuffer out = new StringBuffer();
        int i = 0;

        while (m.find()) {
            String replacement = "<b>" + userWords.get(i++) + "</b>";

            m.appendReplacement(out, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(out);


        return "<html>" + out.toString().replace("\n", "<br>") + "</html>";
    }


    private List<String> parsePlaceholders(String template){
        List<String> foundPlaceholders = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        Matcher matcher = pattern.matcher(template);
        while(matcher.find()){
            foundPlaceholders.add(matcher.group(1));
        }
        return foundPlaceholders;
    }
}
