package bot;

import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstagramBot extends ListenerAdapter {

    // Regex to find Instagram links in messages
    private static final Pattern INSTAGRAM_PATTERN =
        Pattern.compile("https?://(www\\.)?instagram\\.com/[^\\s]+");

    public static void main(String[] args) throws Exception {
        String token = System.getenv("DISCORD_TOKEN");

        if (token == null || token.isEmpty()) {
            System.err.println("❌ Missing DISCORD_TOKEN environment variable!");
            System.exit(1);
        }

        JDABuilder.createDefault(token)
            .enableIntents(GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MESSAGES)
            .addEventListeners(new InstagramBot())
            .build();

        System.out.println("✅ Bot is online!");
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        // Ignore bot messages
        if (event.getAuthor().isBot()) return;

        String content = event.getMessage().getContentRaw();
        Matcher matcher = INSTAGRAM_PATTERN.matcher(content);

        List<String> convertedLinks = new ArrayList<>();

        // Find all Instagram links and convert them
        while (matcher.find()) {
            String original = matcher.group();
            String converted = original.replace("instagram.com", "kkinstagram.com");
            convertedLinks.add(converted);
        }

        if (convertedLinks.isEmpty()) return;

        // Join all converted links and reply
        String reply = String.join("\n", convertedLinks);
        event.getMessage().reply(reply).queue();
    }
}
