package consubanco.tasks;

import consubanco.interactions.ClickPorCoordenadasXY;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static consubanco.usertInterface.CotizadorPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarConvenios implements Task {


    public static AgregarConvenios convenio() {
        return Tasks.instrumented(AgregarConvenios.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(WaitUntil.the(LBL_COTIZADOR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(CBB_SUCURSAL),
                Click.on(SUCURSAL),
                Click.on(CBB_GRUP_CONVENIO),
                ClickPorCoordenadasXY.ir(234,1375), // Coordenadas para seleccionar el grupo de convenios
                Click.on(CBB_CONVENIO),
                ClickPorCoordenadasXY.ir(271,1556) // Coordenadas para seleccionar el grupo de convenios
        );

    }
}
