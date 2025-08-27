package model;

import lombok.Data;

import java.util.List;

@Data
public class CreateOrderModel {

    private String firstName = "Калинка";
    private String lastName = "Малинка";
    private String address = "ул. Ягодки, д.25";
    private String metroStation = "Полянка";
    private String phone = "88005553535";
    private int rentTime = 2;
    private String deliveryDate = "2025-12-26";
    private String comment = "Без комментариев";
    private List<String> color;

    public CreateOrderModel(List<String> color) {
        this.color = color;
    }
}