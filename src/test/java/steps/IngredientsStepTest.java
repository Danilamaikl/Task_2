package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class IngredientsStepTest {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api/ingredients";

    @Step("Получение заказов без авторизации")
    public Response getIngredients() {
        return given()
                .when()
                .get(BASE_URL);
    }
}
