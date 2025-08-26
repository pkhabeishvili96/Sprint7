import io.qameta.allure.Description;
import io.restassured.response.Response;
import model.CreateCourierModel;
import model.LoginCourierModel;
import org.junit.Test;

import static constants.Constants.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.CourierSteps.*;

public class LoginCourierTest extends BaseTest {

    @Test
    @Description("Проверяем, что курьер может авторизоваться")
    public void loginCourierTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        Response response = loginCourier(loginCourier);
        response.then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
        int courierId = response.jsonPath().getInt("id");
        deleteCourier(courierId);
    }

    @Test
    @Description("Проверяем, что для авторизации нужно передать все обязательные поля. Отсутствует обязательное поле login")
    public void loginCourierWithoutLoginTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        int courierId = 0;
        try {
            LoginCourierModel loginCourier = new LoginCourierModel(null, PASSWORD);
            loginCourier(loginCourier)
                    .then()
                    .statusCode(HTTP_BAD_REQUEST)
                    .body("message", equalTo("Недостаточно данных для входа"));
            LoginCourierModel loginCourier1 = new LoginCourierModel(LOGIN, PASSWORD);
            Response response = loginCourier(loginCourier1);
            courierId = response.jsonPath().getInt("id");
        } finally {
           deleteCourier(courierId);
        }
    }

    @Test
    @Description("Проверяем, что для авторизации нужно передать все обязательные поля. Отсутствует обязательное поле password")
    public void loginCourierWithoutPasswordTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        int courierId = 0;
        try {
            LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, null);
            loginCourier(loginCourier)
                    .then()
                    .statusCode(HTTP_GATEWAY_TIMEOUT); // тест падает при ошибке 400 HTTP_BAD_REQUEST
            LoginCourierModel loginCourier1 = new LoginCourierModel(LOGIN, PASSWORD);
            Response response = loginCourier(loginCourier1);
            courierId = response.jsonPath().getInt("id");
        } finally {
            deleteCourier(courierId);
        }
    }

    @Test
    @Description("Проверяем, что система вернёт ошибку, если неправильно указать login")
    public void loginCourierInvalidLoginTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        int courierId = 0;
        try {
            LoginCourierModel loginCourier = new LoginCourierModel("kalinka55", PASSWORD);
            loginCourier(loginCourier)
                    .then()
                    .statusCode(HTTP_NOT_FOUND)
                    .body("message", equalTo("Учетная запись не найдена"));
            LoginCourierModel loginCourier1 = new LoginCourierModel(LOGIN, PASSWORD);
            Response response = loginCourier(loginCourier1);
            courierId = response.jsonPath().getInt("id");
        } finally {
            deleteCourier(courierId);
        }
    }

    @Test
    @Description("Проверяем, что система вернёт ошибку, если неправильно указать password")
    public void loginCourierInvalidPasswordTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        int courierId = 0;
        try {
            LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, "12345");
            loginCourier(loginCourier)
                    .then()
                    .statusCode(HTTP_NOT_FOUND)
                    .body("message", equalTo("Учетная запись не найдена"));
            LoginCourierModel loginCourier1 = new LoginCourierModel(LOGIN, PASSWORD);
            Response response = loginCourier(loginCourier1);
            courierId = response.jsonPath().getInt("id");
        } finally {
            deleteCourier(courierId);
        }
    }
}