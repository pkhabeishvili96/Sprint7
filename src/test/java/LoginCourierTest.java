import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CreateCourierModel;
import model.LoginCourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static constants.Constants.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.CourierSteps.*;

public class LoginCourierTest extends BaseTest {

    @Before
    public void setUp() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
    }

    @Test
    @DisplayName("Авторизация курьера")
    @Description("Проверяем, что курьер может авторизоваться")
    public void loginCourierTest() {
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        loginCourier(loginCourier)
                .then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Авторизация курьера без логина")
    @Description("Проверяем, что для авторизации нужно передать все обязательные поля. Отсутствует обязательное поле login")
    public void loginCourierWithoutLoginTest() {
        LoginCourierModel loginCourier = new LoginCourierModel(null, PASSWORD);
        loginCourier(loginCourier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация курьера без пароля")
    @Description("Проверяем, что для авторизации нужно передать все обязательные поля. Отсутствует обязательное поле password")
    public void loginCourierWithoutPasswordTest() {
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, null);
        loginCourier(loginCourier)
                .then()
                .statusCode(HTTP_BAD_REQUEST) // тест падает при ошибке 400 HTTP_BAD_REQUEST
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация курьера с невалидным логином")
    @Description("Проверяем, что система вернёт ошибку, если неправильно указать login")
    public void loginCourierInvalidLoginTest() {
        LoginCourierModel loginCourier = new LoginCourierModel("kalinka55", PASSWORD);
        loginCourier(loginCourier)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация курьера с невалидным паролем")
    @Description("Проверяем, что система вернёт ошибку, если неправильно указать password")
    public void loginCourierInvalidPasswordTest() {
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, "12345");
        loginCourier(loginCourier)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @After
    public void cleanUp(){
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        Response response = loginCourier(loginCourier);
        if (response.statusCode() == HTTP_OK) {
            int courierId = response.jsonPath().getInt("id");
            deleteCourier(courierId);
        }
    }
}