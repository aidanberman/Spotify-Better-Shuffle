package ServerSide;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class DuplicateRemover {
    private static final Pattern REMIX_PATTERN = Pattern.compile(
        ".*(remix|mix|edit|version|cover|feat|ft|ft.|featuring|radio|acoustic|live|remaster).*",
        Pattern.CASE_INSENSITIVE
    );

    /**
     * Removes duplicate songs, treating remixes/versions as duplicates of the original
     * Also filters out songs that contain the search query keywords in their name
     */
    public static List<Song> removeDuplicates(List<Song> songs, String searchQuery) {
        Map<String, Song> uniqueSongs = new LinkedHashMap<>();
        
        // Parse search query into keywords
        List<String> queryKeywords = parseSearchQuery(searchQuery);

        for (Song song : songs) {
            // Skip songs that contain search query keywords
            if (containsSearchKeywords(song.getName(), queryKeywords)) {
                continue;
            }
            
            String artistName = getArtistNames(song);
            String normalizedKey = getNormalizedKey(song.getName(), artistName);
            
            // Keep the original version, skip remixes/versions
            if (!uniqueSongs.containsKey(normalizedKey)) {
                uniqueSongs.put(normalizedKey, song);
            } else {
                // If current song is a remix and we have the original, skip it
                if (isRemixOrVersion(song.getName())) {
                    continue;
                }
                // If we have a remix and current is original, replace it
                if (isRemixOrVersion(uniqueSongs.get(normalizedKey).getName())) {
                    uniqueSongs.put(normalizedKey, song);
                }
            }
        }

        return new ArrayList<>(uniqueSongs.values());
    }

    /**
     * Parses search query into individual keywords
     */
    private static List<String> parseSearchQuery(String query) {
        return Arrays.stream(query.toLowerCase().split("\\s+"))
            .filter(word -> word.length() > 2) // Ignore short words
            .collect(Collectors.toList());
    }

    /**
     * Checks if song name contains any of the search keywords
     */
    private static boolean containsSearchKeywords(String songName, List<String> keywords) {
        String lowerName = songName.toLowerCase();
        return keywords.stream()
            .anyMatch(keyword -> {
                // Match whole words or phrases to avoid partial matches
                return lowerName.contains(" " + keyword + " ") || 
                       lowerName.startsWith(keyword + " ") ||
                       lowerName.endsWith(" " + keyword) ||
                       lowerName.equals(keyword);
            });
    }

    /**
     * Creates a normalized key for song deduplication (removes remix info)
     */
    private static String getNormalizedKey(String songName, String artist) {
        String cleaned = songName.toLowerCase()
            .replaceAll("\\s*\\(.*?\\)", "") // Remove anything in parentheses
            .replaceAll("\\s*-\\s*(remix|mix|edit|version|cover|feat|ft).*", "") // Remove remix info
            .trim();
        return (artist + " - " + cleaned).toLowerCase();
    }

    /**
     * Checks if a song name indicates it's a remix or version
     */
    private static boolean isRemixOrVersion(String songName) {
        return REMIX_PATTERN.matcher(songName).matches();
    }

    /**
     * Formats artist names from a Song
     */
    private static String getArtistNames(Song song) {
        if (song.getArtists() == null || song.getArtists().isEmpty()) {
            return "Unknown";
        }
        return song.getArtists().stream()
            .map(Song.Artist::getName)
            .collect(Collectors.joining(", "));
    }
}
