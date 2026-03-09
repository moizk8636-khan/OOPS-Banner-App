public class uc7 {
    static class CharacterPatternMap {
        Character character;
        String[] pattern;

        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public Character getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static CharacterPatternMap[] getCharacterPatternMaps() {
        return new CharacterPatternMap[]{
            new CharacterPatternMap('O', new String[]{
                "   *****    ",
                " **     **  ",
                "**       ** ",
                "**       ** ",
                "**       ** ",
                " **     **  ",
                "   *****    "
            }),
            new CharacterPatternMap('P', new String[]{
                "******** ",
                "**    ** ",
                "**    ** ",
                "******** ",
                "**       ",
                "**       ",
                "**       "
            }),
            new CharacterPatternMap('S', new String[]{
                "  *****  ",
                "**     ** ",
                "**      ",
                "  *****  ",
                "       **",
                "**     **",
                "  *****  "
            }),
            new CharacterPatternMap(' ', new String[]{
                "          ",
                "          ",
                "          ",
                "          ",
                "          ",
                "          ",
                "          "
            })
        };
    }

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap charMap : charMaps) {
            if (charMap.getCharacter() == ch) {
                return charMap.getPattern();
            }
        }
        return new String[]{
            "          ",
            "          ",
            "          ",
            "          ",
            "          ",
            "          ",
            "          "
        };
    }

    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        String[] outputLines = new String[7];
        for (int i = 0; i < 7; i++) {
            outputLines[i] = "";
        }

        for (char ch : message.toCharArray()) {
            String[] charPattern = getCharacterPattern(ch, charMaps);
            for (int i = 0; i < 7; i++) {
                outputLines[i] += charPattern[i] + " ";
            }
        }

        for (String line : outputLines) {
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        CharacterPatternMap[] charMaps = getCharacterPatternMaps();
        String message = "OOPS";
        printMessage(message, charMaps);
    }
}
