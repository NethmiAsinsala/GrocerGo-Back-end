package edu.icet.model;

import lombok.*;


@Setter
@Getter
@AllArgsConstructor
@ToString
public class Item {

    private String code;
    private String description;
    private String packSize;
    private Double unitPrice;
    private Integer qtyOnHand;
}
