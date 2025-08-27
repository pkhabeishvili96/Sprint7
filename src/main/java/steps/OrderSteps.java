package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CreateOrderModel;

import static constants.Constants.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создание заказа")
    public static Response createOrder(CreateOrderModel order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order).when()
                .post(POST_ORDER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Отменить заказ")
    public static Response cancelOrder(int track) {
        return given()
                .when()
                .put(String.format(CANCEL_ORDER, track));
    }
}