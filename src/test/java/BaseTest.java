import io.restassured.RestAssured;
import org.junit.BeforeClass;

import static constants.Constants.*;

public class BaseTest {
    @BeforeClass
    public static void setUpClass() {
        RestAssured.baseURI = BASE_URI;
    }
}