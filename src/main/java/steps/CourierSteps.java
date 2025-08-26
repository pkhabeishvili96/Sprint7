package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CreateCourierModel;
import model.LoginCourierModel;

import static constants.Constants.*;
import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создание курьера")
    public static Response createCourier(CreateCourierModel courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(POST_COURIER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Логин курьера в системе")
    public static Response loginCourier(LoginCourierModel loginCourier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(loginCourier)
                .when()
                .post(LOGIN_COURIER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Удаление курьера")
    public static Response deleteCourier(int id) {
        return given()
                .when()
                .delete(String.format(DELETE_COURIER, id));
    }
}
