package org.example.Model;

import java.sql.Date;

public record Bill(int id, String clientName, String productName, int cuantity, float totalPrice, Date date) {
    public Bill(int id, String cumparator, String produs, int cantitate, float totalPrice) {
        this(id, cumparator, produs, cantitate,totalPrice, new Date(System.currentTimeMillis()));
    }
}
