package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElTextoDe {

    public static Question<String> en(Target target) {
        return Question.about("el texto de " + target.getName())
                .answeredBy(actor -> target.resolveFor(actor).waitUntilVisible().getText()
                        .replaceAll("\\s+", " ")
                        .trim());
    }

    private ElTextoDe() {
    }
}
