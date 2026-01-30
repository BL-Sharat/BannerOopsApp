package com.banner;

public class OOPSBannerApp {

    // UC7: Inner static class to store character and its pattern
    static class CharacterPattern {
        private final char ch;
        private final String[] pattern; // 7 lines

        CharacterPattern(char ch, String[] pattern) {
            this.ch = ch;
            this.pattern = pattern;
        }

        public String getLine(int row) {
            return pattern[row];
        }

        public char getCh() {
            return ch;
        }
    }

    public static void main(String[] args) {

        CharacterPattern O = new CharacterPattern('O', new String[] {
                " **** ",
                "*    *",
                "*    *",
                "*    *",
                "*    *",
                "*    *",
                " **** "
        });

        CharacterPattern P = new CharacterPattern('P', new String[] {
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });

        CharacterPattern S = new CharacterPattern('S', new String[] {
                " *****",
                "*     ",
                "*     ",
                " *****",
                "     *",
                "     *",
                "***** "
        });

        CharacterPattern[] word = { O, O, P, S };

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();
            for (CharacterPattern cp : word) {
                line.append(cp.getLine(row)).append(" ");
            }
            System.out.println(line);
        }
    }
}
