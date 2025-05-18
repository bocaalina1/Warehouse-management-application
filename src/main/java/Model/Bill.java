package Model;

import java.sql.Date;

/**
 * bill record
 * @param id
 * @param clientName
 * @param productName
 * @param cuantity
 * @param totalPrice
 * @param date
 */
public record Bill(int id, String clientName, String productName, int cuantity, float totalPrice, Date date) {
    /**
     * Constructor that takes the exact time into consideration
     * @param id
     * @param cumparator
     * @param produs
     * @param cantitate
     * @param totalPrice
     */
    public Bill(int id, String cumparator, String produs, int cantitate, float totalPrice) {
        this(id, cumparator, produs, cantitate,totalPrice, new Date(System.currentTimeMillis()));
    }
}
