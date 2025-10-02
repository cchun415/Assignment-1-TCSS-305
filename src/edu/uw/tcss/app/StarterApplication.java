package edu.uw.tcss.app;

import edu.uw.tcss.model.StoreItem;
import java.math.BigDecimal;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * A driver class for this application.
 *
 * @author Charles Bryan
 * @version Autumn 2024
 */
final class StarterApplication {

    // TODO: read and complete all TODOs. Once completed, remove all TODO comments.

    // TODO: Right-click on this file -> Analyze -> Inspect Code : then clean up all warnings

    // TODO: In the file menu, View -> Tool Windows -> TODO

    // NOTE: a utility class is a class that you never plan on instantiating

    /**
     * A Logger object for all your logging needs.
     * You should move away from using System.out.println as your logging/debugging method.
     */
    // a factory method is a method's who's job is to create/ instantiate class objects
    public static final Logger LOGGER = Logger.getLogger(StarterApplication.class.getName());

    static {
        // Level.ALL - Display ALL logging messages
        // Level.OFF - Display NO logging messages
        LOGGER.setLevel(Level.ALL);
    }

    private StarterApplication() {
        super();
    }

    /**
     * The entry point into this application.
     *
     * @param theArgs the command-line arguments for this program.
     */

    static void main(final String[] theArgs) {
        // TODO read, review, then delete the following 4 LOGGER method calls.

        LOGGER.info(
                """
                        Hello World! My name is Christopher Chun
                            I took CS142 and CS143 at Tacoma Community College
                            Most of my programming experience has been in web development
                            (React, CSS, TS & JS, etc.).
                            Over the summer I created an encryption app.
                            It uses magic squares to scramble text messages and images.
                            I used React with Next.js and leveraged
                            Webgl to animate the image encryption process!
                            Check it out: https://magic-cypher-app.vercel.app/images
                        """);

        // use logger instead of system.out.println for logging info
        // this application is teaching me to move away from that as the main
        // method for logging info to the console.
        final String itemName = "rubber balls";
        final BigDecimal price = new BigDecimal("100.00");
        final int blkQuantity = 5;
        final BigDecimal blkPrice = new BigDecimal("1000.00");

        final StoreItem storeItem = new StoreItem(itemName, price, blkQuantity, blkPrice);

        LOGGER.info(storeItem.toString());
    }
    // why do i need to put final? Feeling more cumbersome
    public static boolean isBlue(final String  theInput) {
        return "BLUE".equalsIgnoreCase(theInput);
    }

}
