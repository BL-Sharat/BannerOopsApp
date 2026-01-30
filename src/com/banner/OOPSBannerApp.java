package com.banner;

public class OOPSBannerApp {

    public static void main(String[] args) {
        String[] banner = buildBanner();
        for (String line : banner) {
            System.out.println(line);
        }
    }

    private static String[] buildBanner() {
        return new String[] {
            getOPattern(0) + getOPattern(0) + getPPattern(0) + getSPattern(0),
            getOPattern(1) + getOPattern(1) + getPPattern(1) + getSPattern(1),
            getOPattern(2) + getOPattern(2) + getPPattern(2) + getSPattern(2),
            getOPattern(3) + getOPattern(3) + getPPattern(3) + getSPattern(3),
            getOPattern(4) + getOPattern(4) + getPPattern(4) + getSPattern(4),
            getOPattern(5) + getOPattern(5) + getPPattern(5) + getSPattern(5),
            getOPattern(6) + getOPattern(6) + getPPattern(6) + getSPattern(6)
        };
    }

    private static String getOPattern(int row) {
        String[] o = {
            " **** ",
            "*    *",
            "*    *",
            "*    *",
            "*    *",
            "*    *",
            " **** "
        };
        return o[row] + "  ";
    }

    private static String getPPattern(int row) {
        String[] p = {
            "****** ",
            "*     *",
            "*     *",
            "****** ",
            "*      ",
            "*      ",
            "*      "
        };
        return p[row] + " ";
    }

    private static String getSPattern(int row) {
        String[] s = {
            " *****",
            "*     ",
            "*     ",
            " *****",
            "     *",
            "     *",
            "***** "
        };
        return s[row];
    }
}
