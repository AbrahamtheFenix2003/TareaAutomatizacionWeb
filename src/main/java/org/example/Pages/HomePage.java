package org.example.Pages;


import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {

    //  SIGN UP

    public static final Target BTN_SIGN_UP = Target.the("Boton para hacer el registro")
            .located(By.id("signin2"));

    public static final Target REGISTER = Target.the("Campo de registro")
            .located(By.id("sign-username"));

    public static final Target PASS_WORD = Target.the("Campo de contrasena")
            .located(By.id("sign-password"));

    public static final Target BTN_REGISTER = Target.the("Boton Registrar")
            .located(By.xpath("//button[text()='Sign up']"));

    //  LOG IN

    public static final Target BTN_LOGIN = Target.the("Boton para iniciar sesion")
            .located(By.id("login2"));

    public static final Target TXT_LOGIN_USERNAME = Target.the("Campo de usuario login")
            .located(By.id("loginusername"));

    public static final Target TXT_LOGIN_PASSWORD = Target.the("Campo de contrasena login")
            .located(By.id("loginpassword"));

    public static final Target BTN_LOGIN_INGRESAR = Target.the("Boton Log in")
            .located(By.xpath("//button[text()='Log in']"));

    public static final Target LBL_NOMBRE_USUARIO = Target.the("Nombre del usuario en el nav")
            .located(By.id("nameofuser"));
}