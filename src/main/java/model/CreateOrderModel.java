package model;

import java.util.List;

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

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMetroStation() {
        return this.metroStation;
    }

    public void setMetroStation(String metroStation) {
        this.metroStation = metroStation;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRentTime() {
        return this.rentTime;
    }

    public void setRentTime(int rentTime) {
        this.rentTime = rentTime;
    }

    public String getDeliveryDate() {
        return this.deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<String> getColor() {
        return this.color;
    }

    public void setColor(List<String> color) {
        this.color = color;
    }
}