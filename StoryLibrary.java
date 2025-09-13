package MadLibs;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class StoryLibrary {
    private final List<Story> stories;
    private final Random random = new Random();

    public StoryLibrary() {
        stories = new ArrayList<>();
        populateStories();
    }

    public Story getRandomStory() {
        if (stories.isEmpty()) {
            return null;
        }
        return stories.get(random.nextInt(stories.size()));

    }

    private void populateStories() {
        String pizzaTemplate = "Pizza was invented by a [adjective] [nationality] chef name [name] . \n" +
                "to make a pizza, you need to take a lump of [noun], and make a thin, round [adjective] [noun]. \n" +
                "Then you cover it wth [adjective] sauce , [adjective] cheese, and fresh chopped [plural noun]. \n" +
                "Next you have to bake it in a very hot [noun]. When it is done , cut into [number] [shapes]. ";
        stories.add(new Story("This History of Pizza", pizzaTemplate));

        String tripTemplate ="Yesterday, I went to the zoo with my [adjective] friend.\n" +
                "We saw a huge [noun] swinging from a [type of plant].\n" +
                "Then, we saw a family of [plural noun] [verb, present participle] near a big rock.\n" +
                "The funniest thing was a [animal] that tried to [verb] my [item].\n" +
                "It was a [adjective] and unforgettable day!";
        stories.add(new Story("A Trip to the Zoo", tripTemplate));

        String schoolTemplate = "On my first day of school, I was so [emotion].\n" +
                "I wore a [color] [item of clothing] and packed my [noun] in my backpack.\n" +
                "My teacher, Mrs. [last name], was very [adjective].\n" +
                "For lunch, we had [food item], which was surprisingly [adjective].\n" +
                "My favorite part of the day was when we got to [verb] in the gym.";
        stories.add(new Story("The First Day of School", schoolTemplate));

    }
}

