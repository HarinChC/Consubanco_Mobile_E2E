package consubanco.usertInterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CotizadorPage {
//PANTALLA COTIZADOR O NUEVA SOLICITUD
    public static final Target LBL_COTIZADOR = Target.the("LBL Cotizador pantalla de nueva solicitud").
            located(By.xpath("//android.widget.TextView[@text='Cotizador']"));

    // CBO DE SUCURSAL
    public static final Target CBB_SUCURSAL = Target.the("CBO Sucursal, campo de seleccionar la  sucursal").
            located(By.id("com.consubanco.ecsb:id/selectorAgreementSucursal"));
    public static final Target SUCURSAL = Target.the("Seleccionar sucursal Consupago Cd. de México, D.F. - Corporativo.").
            located(By.id("com.consubanco.ecsb:id/selectorAgreementGroups"));

//CBO DE CONVENIO
    public static final Target CBB_GRUP_CONVENIO = Target.the("CBO Convenios, campo de seleccionar Grupo convenio").
            located(By.id("com.consubanco.ecsb:id/selectorAgreementGroups"));
// CBO EL  CONVENIO
    public static final Target CBB_CONVENIO = Target.the("CBO Convenios, campo de seleccionar el Convenio").
            located(By.id("com.consubanco.ecsb:id/selectorAgreements"));
    public static final Target CBB_SEL_CONVENIO = Target.the("CBO Convenios, campo de seleccionar el Convenio").
            located(By.id("com.consubanco.ecsb:id/selectorAgreements"));

//RENOVACION
    public static final Target RENOVACION_NO = Target.the("BTN No requiero renovacion").
            located(By.id("com.consubanco.ecsb:id/buttonNo"));
//COTIZAR POR
    public static final Target DESEA_COTIZAR_POR = Target.the("CBO Desea cotizar por").
            located(By.id("com.consubanco.ecsb:id/selectorQuoterType"));
// CBO POR MONTO
    public static final Target COTIZAR_MONTO = Target.the("CBO por monto").
            located(By.id("com.consubanco.ecsb:id/checkBoxSameDiscount"));
// CBO POR PLAZO
    public static final Target TXT_MONTO = Target.the("TXT ingresar el monto solicitado").
            located(By.id("com.consubanco.ecsb:id/editTextAmountLoan"));

    public static final Target BTN_COTIZAR = Target.the("BTN Cotizar").
            located(By.id("com.consubanco.ecsb:id/btnNext"));





}
