
package edu.uw.tcss.model;

import java.math.BigDecimal;

/**
 * @author Chris Chun
 * @version 1.1
 */
public final class StoreItem implements Item {

    /**
     * the store item's name
     */
    private final String myName;

    /**
     * the store item's price
     */
    private BigDecimal myPrice = new BigDecimal(0);

    /**
     * the bulk quantity of the item
     */
    private int myBq;

    /**
     * the bulk price of the item
     */
    private BigDecimal myBp = new BigDecimal(0);

    /**
     * @param theName  store item name
     * @param thePrice price of the store item
     */
    public StoreItem(final String theName, final BigDecimal thePrice) {
        super();
        validate2ArgConstructor(theName, thePrice);
        myName = theName;
        myPrice = thePrice;
    }

    /**
     *
     * @param theName  the name of the store item
     * @param thePrice the price of the store item
     * @param theBq    the bulk quantity of the store item
     * @param theBp    the bulk price of thes tore item
     */
    public StoreItem(final String theName,
                     final BigDecimal thePrice,
                     final int theBq,
                     final BigDecimal theBp) {
        super();
        validate4ArgConstructor(theName, thePrice, theBq, theBp);
        myName = theName;
        myPrice = thePrice;
        myBq = theBq;
        myBp = theBp;
    }

    /**
     * Two argument constructor validation
     * @param theName the name of the store item
     * @param thePrice the price of the store item
     */
    private void validate2ArgConstructor(final String theName, final BigDecimal thePrice) {
        if (null == theName) {
            throw new NullPointerException("the name of the store item is null");
        }
        if (theName.isEmpty()) {
            throw new IllegalArgumentException("The name of the store item is empty");
        }
        if (0 > thePrice.compareTo(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("The price of the store item is negative");
        }
    }

    /**
     * 4 argument constructor validation
     * @param theName the name of the store item
     * @param thePrice the price of the store item
     * @param theBq the bulk quantity of the store item
     * @param theBp the bulk price of the store item
     */
    private void validate4ArgConstructor(final String theName, final BigDecimal thePrice,
                                     final int theBq, final BigDecimal theBp) {

        // reuse the two arg constructor validation
        validate2ArgConstructor(theName, thePrice);

        if (0 > theBq) {
            throw new IllegalArgumentException("Cannot have negative bulk quantity ");
        }
        if (0 > theBp.compareTo(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Cannot have negative bulk price ");
        }
    }

    @Override
    public String getName() {
        if (null == myName) {
            throw new NullPointerException("The name of the store item is null");
        }
        return myName;
    }

    @Override
    public BigDecimal getPrice() {
        return myPrice;
    }

    @Override
    public int getBulkQuantity() {
        return myBq;
    }

    @Override
    public BigDecimal getBulkPrice() {
        return myBp;
    }

    @Override
    public boolean isBulk() {
        // if the bulk quantity is greater then zero then
        // the store item comes in bulk
        return 0 != myBq;
    }

    /**
     *
     * @return boolean
     */
    public String toString() {
        return "Product name: " + myName + "\n"
                + "Product Price: " + myPrice + "\n"
                + "Bulk Quantity: " + myBq + "\n"
                + "Bulk Price: " + myBp;
    }
}
