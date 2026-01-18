package uistore;

import org.openqa.selenium.By;

public class LanguagepageAfterJoinInLocators {
    
    //public static By hoverOnSign=By.xpath("//span[text()='Sign in']");
    public By hoverOnDropdown=By.xpath("//div[@class='language-switch pc-show']");

    //Iniciar sesión'
    public By Espanol=By.xpath("(//a[text()='Español'])[1]");
    public By submit=By.cssSelector("button#sign-in-submit");

    //S'identifier--> text for france to verify
    public By Français=By.xpath("(//a[text()='Français'])[1]");
  
    //Einloggen
    public By Deutsch=By.xpath("(//a[text()='Deutsch'])[1]");
   
    //Войти
    public By Russian=By.xpath("(//a[text()='Русский язык'])[1]");

     //ログイン
     public By Japanese=By.xpath("(//a[text()='日本語'])[1]");
   
     //Sign In
     public By English=By.xpath("(//a[text()='English'])[1]");
}
