import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

public class VideoDownloader {

    private static final Pattern YOUTUBE_PATTERN =
        Pattern.compile("(?i)(youtube\\.com|youtu\\.be)");
    private static final Pattern INSTAGRAM_PATTERN =
        Pattern.compile("(?i)instagram\\.com");

    public static void main(String[] args) throws IOException, InterruptedException {
        if (args.length != 1) {
            System.err.println("Usage: java VideoDownloader <url>");
            System.exit(1);
        }

        String url = args[0];
        String platform = detectPlatform(url);

        if (platform == null) {
            System.err.println("Unsupported platform. Only YouTube and Instagram are supported.");
            System.exit(1);
        }

        System.out.println("Platform detected: " + platform);

        Path downloadsDir = Paths.get("downloads");
        if (!Files.exists(downloadsDir)) {
            Files.createDirectories(downloadsDir);
        }

        String outputTemplate = downloadsDir.toAbsolutePath() + "/%(title)s.%(ext)s";

        ProcessBuilder pb = new ProcessBuilder("yt-dlp", "-o", outputTemplate, url);
        pb.redirectErrorStream(true);
        Process process = pb.start();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }

        int exitCode = process.waitFor();
        if (exitCode != 0) {
            System.err.println("yt-dlp exited with code " + exitCode);
            System.exit(exitCode);
        }

        System.out.println("Download complete. File saved to: " + downloadsDir.toAbsolutePath());
    }

    private static String detectPlatform(String url) {
        if (YOUTUBE_PATTERN.matcher(url).find()) return "YouTube";
        if (INSTAGRAM_PATTERN.matcher(url).find()) return "Instagram";
        return null;
    }
}
