package pages;

public class PageMethods {

    private final String BASE_URL = "https://qa-desk.education-services.ru";

    public PageMethods() {
        System.setProperty("webdriver.chrome.driver", ".\\src\\main\\resources\\chromedriver.exe ");
    }

    public String getBASE_URL() {
        return BASE_URL;
    }
}
