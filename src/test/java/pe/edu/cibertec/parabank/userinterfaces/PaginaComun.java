package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaComun {

    public static final Target MENSAJE_RESULTADO = Target.the("mensaje de resultado")
            .locatedBy("//div[@id='openAccountResult']//h1[contains(@class,'title')]"
                    + " | //div[@id='showResult']//h1[contains(@class,'title')]"
                    + " | //div[@id='billpayResult']//h1[contains(@class,'title')]");

    private PaginaComun() {
    }
}
