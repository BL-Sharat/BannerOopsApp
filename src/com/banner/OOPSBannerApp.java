package com.banner;

/**
 * OOPSBannerApp UC1 - OOPS Banner Display Application
 *
 * This class demonstrates a simple Java application that displays the Object
 * Oriented Programming System acronym to the console.
 *
 * @author Developer
 * @version 1.0
 */
public class OOPSBannerApp {

	public static void main(String[] args) {

	    String[] banner = {
	        String.join("", " ****", "    ", "****", "    ", "******", "   ", "***** "),
	        String.join("", "*    *", "  ", "*    *", "   ", "*", "        ", "*    *"),
	        String.join("", "*    *", "  ", "*    *", "   ", "*", "        ", "*    *"),
	        String.join("", "*    *", "  ", "*    *", "   ", "******", "   ", "***** "),
	        String.join("", "*    *", "  ", "*    *", "        ", "*", "   ", "*     "),
	        String.join("", "*    *", "  ", "*    *", "        ", "*", "   ", "*     "),
	        String.join("", " ****", "    ", "****", "    ", "******", "   ", "*     ")
	    };

	    for (String line : banner) {
	        System.out.println(line);
	    }
	}

    }

