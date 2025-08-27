import io.qameta.allure.Description;
import java.util.List;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CreateOrderModel;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.hamcrest.Matchers.notNullValue;
import static steps.OrderSteps.cancelOrder;
import static steps.OrderSteps.createOrder;
import static java.net.HttpURLConnection.*;

@RunWith(Parameterized.class)
public class CreateOrderTest extends BaseTest {

    private List<String> color;

    public CreateOrderTest(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} {1}")
    public static Object[] getColor() {
        return new Object[][] {
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {List.of()}
        };
    }

    @Test
    @DisplayName("Создание заказа с цветом")
    @Description("Проверяем выбор цвета в заказе")
    public void createOrderColorTest() {
        CreateOrderModel order = new CreateOrderModel(color);
        createOrder(order)
                .then()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue());
    }

    @After
    public void cleanUp(){
        CreateOrderModel order = new CreateOrderModel(color);
        Response response = createOrder(order);
        if (response.statusCode() == HTTP_CREATED) {
            int track = response.jsonPath().getInt("track");
            cancelOrder(track);
        }
    }
}