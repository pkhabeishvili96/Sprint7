import io.qameta.allure.Description;
import org.junit.Test;

import static constants.Constants.*;
import static io.restassured.RestAssured.given;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.notNullValue;

public class ListOrderTest extends BaseTest {

    @Test
    @Description("Проверяем, что в тело ответа возвращается список заказов")
    public void getListOrderTest() {
        given()
                .when()
                .get(GET_ORDER)
                .then()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }
}