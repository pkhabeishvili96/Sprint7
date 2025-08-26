import io.qameta.allure.Description;
import io.restassured.response.Response;
import model.CreateCourierModel;
import model.LoginCourierModel;
import org.junit.Test;

import static constants.Constants.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.CourierSteps.*;

public class CreateCourierTest extends BaseTest {

    @Test
    @Description("Проверяем, что можно создать нового курьера")
    public void createCourierTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        Response response = loginCourier(loginCourier);
        int courierId = response.jsonPath().getInt("id");
        deleteCourier(courierId);
    }

    @Test
    @Description("Проверяем, что нельзя создать двух одинаковых курьеров")
    public void repeatCreateCourierTest() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        createCourier(courier)
               .then()
               .statusCode(HTTP_CONFLICT)
               .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        Response response = loginCourier(loginCourier);
        int courierId = response.jsonPath().getInt("id");
        deleteCourier(courierId);
    }

    @Test
    @Description("Проверяем, что для создания курьера, нужно передать все обязательные поля")
    public void createCourierWithRequiredFields() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, PASSWORD, null);
        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
        LoginCourierModel loginCourier = new LoginCourierModel(LOGIN, PASSWORD);
        Response response = loginCourier(loginCourier);
        int courierId = response.jsonPath().getInt("id");
        deleteCourier(courierId);
    }

    @Test
    @Description("Проверяем, что для создания курьера, нужно передать все обязательные поля. Отсутствует обязательное поле login")
    public void createCourierWithoutLogin() {
        CreateCourierModel courier = new CreateCourierModel(null, PASSWORD, null);
        createCourier(courier)
               .then()
               .statusCode(HTTP_BAD_REQUEST)
               .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @Description("Проверяем, что для создания курьера, нужно передать все обязательные поля. Отсутствует обязательное поле password")
    public void createCourierWithoutPassword() {
        CreateCourierModel courier = new CreateCourierModel(LOGIN, null, null);
        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}