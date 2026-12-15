package stellaburger.ua.createuser;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;



public class UserApiClient {

    @Step("Создание пользователя с email: {0} и паролем: {1}")
    public void createUser(String email, String password) {
        UserData userData = new UserData(
                email,
                password,
                "Test User " + System.currentTimeMillis()
        );

        System.out.println("📤 Отправка запроса на регистрацию: " + userData.getEmail());

        Response response = given()
                .contentType(ContentType.JSON)
                .body(userData)
                .post("https://qa-stellarburgers.education-services.ru/api/auth/register");

        System.out.println("🔢 Статус ответа API: " + response.statusCode());
        String body = response.body().asString();
        System.out.println("📄 Тело ответа API: " + body);

        if (response.statusCode() != 200) {
            throw new RuntimeException("❌ Ошибка регистрации пользователя. Статус: " + response.statusCode() + ", Ответ: " + body);
        }
    }

    @Step("Удаление пользователя с email: {0}")
    public void deleteUser(String email) {
        UserData userData = new UserData(email, "123456", null);

        Response response = given()
                .contentType(ContentType.JSON)
                .body(userData)
                .delete("https://qa-stellarburgers.education-services.ru/api/auth/delete");

        System.out.println("🗑️ Удаление пользователя. Статус: " + response.statusCode());

        if (response.statusCode() != 200) {
            throw new RuntimeException("❌ Ошибка удаления пользователя. Статус: " + response.statusCode());
        }
    }
} 