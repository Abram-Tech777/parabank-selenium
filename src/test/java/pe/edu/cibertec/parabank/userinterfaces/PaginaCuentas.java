package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCuentas {

    public static final Target ENLACE_RESUMEN = Target.the("enlace Accounts Overview")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Accounts Overview']");

    public static final Target ENLACE_ABRIR_CUENTA = Target.the("enlace Open New Account")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Open New Account']");

    public static final Target ENLACE_TRANSFERIR = Target.the("enlace Transfer Funds")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Transfer Funds']");

    public static final Target TIPO_CUENTA = Target.the("tipo de cuenta")
            .locatedBy("#type");

    public static final Target CUENTA_ORIGEN_APERTURA = Target.the("cuenta origen de la apertura")
            .locatedBy("//div[@id='openAccountForm']//select[@id='fromAccountId']");

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .locatedBy("//div[@id='openAccountForm']//input[@type='button']");

    public static final Target NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("#newAccountId");

    public static final Target PRIMERA_CUENTA = Target.the("primera cuenta del resumen")
            .locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");

    public static final Target MONTO_TRANSFERENCIA = Target.the("monto a transferir")
            .locatedBy("#amount");

    public static final Target CUENTA_ORIGEN_TRANSFERENCIA = Target.the("cuenta origen de la transferencia")
            .locatedBy("//form[@id='transferForm']//select[@id='fromAccountId']");

    public static final Target CUENTA_DESTINO_TRANSFERENCIA = Target.the("cuenta destino de la transferencia")
            .locatedBy("//form[@id='transferForm']//select[@id='toAccountId']");

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//form[@id='transferForm']//input[@type='submit']");

    public static final Target RESULTADO_TRANSFERENCIA = Target.the("resultado de la transferencia")
            .locatedBy("//div[@id='showResult']/p[span[@id='amountResult']]");

    public static Target saldoDe(String cuenta) {
        return Target.the("saldo de la cuenta " + cuenta)
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='{0}']]/td[2]")
                .of(cuenta);
    }

    private PaginaCuentas() {
    }
}
