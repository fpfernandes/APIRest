// 1 - Package
package petstore;

// 2 - Imports / Framework and libraries
import java.io.IOException;
import java.nio.file.Files; 
import java.nio.file.Paths;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.withArgs;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

 
// 3 - Classes
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)  
public class PetTest {
    // 3.1 - Attributes
        static String uri = "https://petstore.swagger.io/v2/pet";
        static String uri2 = "https://petstore.swagger.io/v2/user";
        static String uri3 = "https://petstore.swagger.io/v2/store/order";
        static String ct = "application/json"; // content-type
        static int petId = 87886;  // id do animal
        static String petName = "Bichento";
        static String categoryName = "cat";
        static String tag0Name = "vacinado";
        static int userId = 160128;  // id do usuário
        static String username = "hgranger"; // nome do usuário
        static String firstName = "Hermione";
        static String lastName = "Granger"; 
        static String email = "hgranger@email.com";
        static String password = "Test12345678";
        static String phone = "08896524123";
        static int orderId = 15;
        static int quantity = 1;
        static String status = "placed";
        static String status2 = "sold";
        static Boolean complete = true;
        static String statusPet = "sold";
 
    // 3.2 - Functions and Methods
    public String lerJson(String caminhoJson) throws IOException {
        return new String(Files.readAllBytes(Paths.get(caminhoJson)));

    } 
 
   
    // 3.3 - Test Cases
    @Test @Order(1)
    public void postPet() throws IOException {
        String jsonBody = lerJson("data/pet.json");
       
        given()                                                 
            .contentType(ct)       
            .log().all()                                       
            .body(jsonBody)                                   
        .when()                                              
            .post(uri)                                      
        .then()                                            
            .log().all()                                  
            .statusCode(200)          
            .body("name", is(petName));       
           
       
    } 

    @Test @Order(2)
    public void postUser() throws IOException {
        String jsonBody = lerJson("data/user.json");

        // Grande linha de comando para realizar um metodo de API
        given()                                
            .contentType(ct)   
            .log().all()                       
            .body(jsonBody)                    
        .when()                                
            .post(uri2)                         
        .then()
            .log().all()                       
            .statusCode(200)                   
            .body("message", is("160128"));       
            
    }  

    @Test @Order(3)
    public void PostStore() throws IOException {
        String jsonBody = lerJson("data/order.json");
        given()
            .contentType(ct)
            .log().all()
            .body(jsonBody)
        .when()
            .post(uri3)
        .then()
            .log().all()
            .statusCode(200)
            .body("id", is(orderId))
            .body("petId", is(petId))
            .body("quantity", is(quantity))
            .body("status", is(status))
            .body("complete", is(complete));

    }  

    @Test @Order(4)
    public void updatePetStatus() throws IOException {
    String jsonBody = lerJson("data/pet.json")
        .replace("\"available\"", "\"sold\"");

    given()
        .contentType(ct)
        .log().all()
        .body(jsonBody)
    .when()
        .put(uri)
    .then()
        .log().all()
        .statusCode(200)
        .body("status", is("sold"));

    }

    @Test @Order(5)
    public void GetPet(){
    given()
        .contentType(ct)
        .log().all()
    .when()
        .get(uri + "/" + petId)
    .then()
        .log().all()
        .statusCode(200)
        .body("id", is(petId))
        .body("name", is(petName))
        .body("category.name", is(categoryName))
        .body("tags[0].name", is(tag0Name))
        .body("status", is(status2));

    } 

    @Test @Order(6)
    public void GetOrder(){
        given()                        
            .contentType(ct)          
            .log().all()
            .header("", "api_key: " + TestUser.login())
        .when()                       
            .get(uri3 + "/" + orderId)   
        .then()
            .log().all()
            .statusCode(200)
            .body("id", is(orderId))
            .body("petId", is(petId))
            .body("quantity", is(quantity))
            .body("status", is(status))
            .body("complete", is(complete));

    }  
       
} 