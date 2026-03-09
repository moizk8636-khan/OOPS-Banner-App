import java.util.HashMap;

public class uc8 {
    public static HashMap<Character, String[]> createCharacterMaps() {
        HashMap<Character, String[]> charMaps = new HashMap<>();
        charMaps.put('O', new String[]{
            "   *****    ",
            " **     **  ",
            "**       ** ",
            "**       ** ",
            "**       ** ",
            " **     **  ",
            "   *****    "
        });

        charMaps.put('P', new String[]{
            "******** ",
            "**    ** ",
            "**    ** ",
            "******** ",
            "**       ",
            "**       ",
            "**       "
        });

        charMaps.put('S', new String[]{
            "  *****  ",
            "**     ** ",
            "**      ",
            "  *****  ",
            "       **",
            "**     **",
            "  *****  "
        });

        return charMaps;
    }

    public static void displayBanner(String message, HashMap<Character, String[]> charMaps) {
        int patternHeight = charMaps.get('O').length; 
        for (int line = 0; line < patternHeight; line++) {
            StringBuilder outputLine = new StringBuilder();
            for (char ch : message.toCharArray()) {
                String[] pattern = charMaps.getOrDefault(ch, new String[]{
                    "          ",
                    "          ",
                    "          ",
                    "          ",
                    "          ",
                    "          ",
                    "          "
                });
                outputLine.append(pattern[line]);
            }
            System.out.println(outputLine.toString());
        }
    }

    public static void main(String[] args) {
        HashMap<Character, String[]> charMaps = createCharacterMaps();
        String message = "OOPS";
        displayBanner(message, charMaps);
    }
}
