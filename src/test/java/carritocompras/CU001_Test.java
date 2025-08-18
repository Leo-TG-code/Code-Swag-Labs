package test.java.carritocompras;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import main.java.pageEvents.CC_PasosFuncionales;
import main.java.pageObjects.CC_Localizadores;
import main.java.utils.GG_ElementFetch;
import main.java.utils.GG_Eventos;
import main.java.utils.GG_OpenCSV;
import main.java.utils.GG_Utils;

import java.io.IOException;
import com.opencsv.exceptions.CsvValidationException;

public class CU001_Test extends CC_Test {

	
    //  Flujo principal con CSV
    @Test(enabled = true, dataProvider = "Data")
    public void CC_QA_Automatizacion(String args[]) throws InterruptedException {
        // args = {user, pass, producto1, producto2, producto3, total, nombre, apellido, zip, eliminarP}
        GG_Utils.infoTestCase("Carrito de compras", "Validar la generación de una compra agregando y eliminando producto(s)");

        CC_PasosFuncionales.iniciarSesion(args[0], args[1], "1");
        CC_PasosFuncionales.seleccionarProducto(args[2], args[3], args[4], args[5], "2");
        CC_PasosFuncionales.verificarCarrito(args[2], args[3], args[4], "3");


     // Verifica que el arreglo de argumentos tenga al menos 10 elementos, 
     // que el argumento en la posición 9 no sea nulo, 
     // y que el argumento en la posición 6 no esté vacío (ignorando espacios).
     // Si se cumplen todas estas condiciones, se procede a eliminar un producto 
     // utilizando el valor de args[6] como identificador y el código "3.1" como parámetro adicional.
        if (args.length > 9 && args[9] != null && !args[6].trim().isEmpty()) {
            CC_PasosFuncionales.eliminarProducto(args[6].trim(), "3.1");
        }

        CC_PasosFuncionales.CheckoutDatos(args[7], args[8], args[9], "4");
        CC_PasosFuncionales.finalizarCompraYLogout("5");
    }

		@DataProvider(name = "Data")
		public Object[][] cargarDatos() throws IOException, CsvValidationException {

			return GG_OpenCSV.getCSVParameters("CSVParametersCarritoCompras.csv", 10);
			
		}
	
		



   
}//FIN BASED TEST
