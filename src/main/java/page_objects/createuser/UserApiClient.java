package page_objects.createuser;


import io.restassured.http.ContentType;
import io.restassured.response.Response; // ✅ ПРАВИЛЬНЫЙ ИМПОРТ
import static io.restassured.RestAssured.given;

public class UserApiClient {

    public void createUser(String email, String password) {
        String jsonBody = String.format(
                "{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"Test User %d\"}",
                email, password, System.currentTimeMillis()
        );

        System.out.println("📤 Отправка запроса на регистрацию: " + jsonBody);

        Response response = given()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .post("https://qa-stellarburgers.education-services.ru/api/auth/register");

        System.out.println("🔢 Статус ответа API: " + response.statusCode());
        String body = response.body().asString();
        System.out.println("📄 Тело ответа API: " + body);

        if (response.statusCode() != 200) {
            throw new RuntimeException("❌ Ошибка регистрации пользователя. Статус: " + response.statusCode() + ", Ответ: " + body);
        }
    }

    public void deleteUser(String email) {
        String jsonBody = "{\"email\": \"" + email + "\", \"password\": \"123456\"}";

        Response response = given()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .post("https://qa-stellarburgers.education-services.ru/api/auth/delete");

        System.out.println("🗑️ Удаление пользователя. Статус: " + response.statusCode());
    }
}