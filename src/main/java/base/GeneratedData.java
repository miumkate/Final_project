package base;

import com.github.javafaker.Faker;
import product.ModelProduct;
import user.ModelUser;

import java.util.Random;

public class GeneratedData {

    private final static String[] CONDITION = {"Новый", "Б/У"};
    private final static String[] CATEGORY = {"Авто", "Книги", "Садоводство", "Хобби", "Технологии"};
    private final static String[] CITY = {"Москва", "Санкт-Петербург","Новосибирск", "Екатеринбург","Нижний Новгород", "Казань"};

    Faker faker = new Faker();

    public ModelUser getNewUser(){
        return new ModelUser(
                faker.internet().emailAddress(),
                faker.internet().password(6,20));
    }

    public ModelProduct getNewProduct(){
        return new ModelProduct(
                getNameOfProduct(),
                getCategory(),
                getCondition(),
                getCity(),
                getDescriptionOfProduct(),
                getCostOfProduct());
    }

    public String getEmail(){
        return faker.internet().emailAddress();
    }

    public String getPassword(){
        return faker.internet().password(6,20);
    }


    public String getNameOfProduct(){
        return faker.book().title();
    }

    public String getDescriptionOfProduct(){
        return String.format("Автор книги %s. Жанр: %s. Издательство: %s. ",  faker.book().author(), faker.book().genre(), faker.book().publisher());
    }

    public String getCostOfProduct(){
        return String.valueOf(faker.number().numberBetween(1000, 9000));
    }


    public String getCity(){
        Random random = new Random();
        int index = random.nextInt(CITY.length);
        return CITY[index];
    }

    public String getCondition(){
        Random random = new Random();
        int index = random.nextInt(CONDITION.length);
        return CONDITION[index];
    }

    public String getCategory(){
        Random random = new Random();
        int index = random.nextInt(CATEGORY.length);
        return CATEGORY[index];
    }
}