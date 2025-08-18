package main.java.pageEvents;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import main.java.pageObjects.CC_Localizadores;
import main.java.utils.GG_ElementFetch;
import main.java.utils.GG_Eventos;
import main.java.utils.GG_Utils;
import main.java.utils.GG_Validations;
import test.java.carritocompras.CC_Test;

//En esta clase se ejecutan los Pasos de la P�gina.
public class CC_PasosFuncionales extends CC_Test {

	public CC_PasosFuncionales(WebDriver driver) {
		CC_Test.driver = driver;
	}
	
	public static void iniciarSesion(String usuario, String contrasena, String xNumero) {
		
		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

		try {
			GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

			WebDriverWait wait = new WebDriverWait(driver, 50);
			GG_ElementFetch elementFetch = new GG_ElementFetch();
			
			Thread.sleep(1000);

			//Se escribe el Nombre del Usuario
			WebElement inputNombreUsuarioElement = elementFetch.getWebElement("XPATH", CC_Localizadores.inputUsuario);
			wait.until(ExpectedConditions.visibilityOf(inputNombreUsuarioElement));
			GG_Eventos.writeOnInput(inputNombreUsuarioElement, usuario);
			
			Thread.sleep(3000);

			//Se escribe la Contrasena
			WebElement inputContrasenaElement = elementFetch.getWebElement("XPATH", CC_Localizadores.inputContrasena);
			wait.until(ExpectedConditions.visibilityOf(inputContrasenaElement));
			GG_Eventos.writeOnInput(inputContrasenaElement, contrasena);
			
			Thread.sleep(5000);

			//Click en Boton rojo LOGIN
			WebElement buttonIniciarSesionElement = elementFetch.getWebElement("XPATH", CC_Localizadores.buttonIniciarSesion);
			wait.until(ExpectedConditions.elementToBeClickable(buttonIniciarSesionElement));
			GG_Eventos.clickButton(buttonIniciarSesionElement);
			
			Thread.sleep(2000);

			//Verifica si se llego a la segunda pantalla.
			WebElement labelPaginaProductosElement = elementFetch.getWebElement("XPATH", CC_Localizadores.labelPaginaProductos);
			wait.until(ExpectedConditions.visibilityOf(labelPaginaProductosElement));
			String textoPagina = labelPaginaProductosElement.getText();

			GG_Validations.trueBooleanCondition(textoPagina.equalsIgnoreCase("Products"),
					"Se ha ingresado correctamente a la pagina: " + textoPagina,
					"No se ha ingresado correctamente a la pagina: ", currentEvent);
			
			Thread.sleep(2000);
			
			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);
			
		} catch (Exception e) {
			GG_Utils.eventFailed(currentEvent, e.getMessage());
		}
	}//FIN INICIAR SESION
	

	public static void seleccionarProducto(String producto, String producto2, String producto3 ,String totalProductos, String xNumero) {
		int xCuenta = 0;
		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

		try {
			//Número de orden de ejecución 
			GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

			WebDriverWait wait = new WebDriverWait(driver, 50);
			GG_ElementFetch elementFetch = new GG_ElementFetch();

			List<WebElement> listProductosElement = elementFetch.getListWebElements("XPATH", CC_Localizadores.listProductos);
			wait.until(ExpectedConditions.visibilityOfAllElements(listProductosElement));
			
			Thread.sleep(2000);
			
			//Se recorre la Lista para buscar los Productos a seleccionar
			for (int i = 0; i < listProductosElement.size(); i++) {
				String nombreProducto = listProductosElement.get(i).getText();
				if ((nombreProducto.equalsIgnoreCase(producto)) || (nombreProducto.equalsIgnoreCase(producto2))||
						(nombreProducto.equalsIgnoreCase(producto3))) {
					//Se selecciona el producto
					xCuenta += 1;
					GG_Utils.outputInfo("-- Producto Nro. " + xCuenta + " a seleccionar: '" + nombreProducto + "'");
					
					//Hacer Click en el Producto seleccionado
					WebElement buttonAgregarElement = elementFetch.getWebElement("XPATH", CC_Localizadores.buttonAgregarCarro.replace("0", String.valueOf(i+1)));
					GG_Eventos.clickButton(buttonAgregarElement);
					
					Thread.sleep(2000);
				}
			}
			
			Thread.sleep(2000);
			
			//Se verifica que el carrito tenga el mismo numero que los Productos seleccionados
			WebElement spanCarritoElement = elementFetch.getWebElement("XPATH", CC_Localizadores.labelNumeroCarrito);
			wait.until(ExpectedConditions.visibilityOf(spanCarritoElement));
			String cantidadCarrito = spanCarritoElement.getText();
			
			GG_Validations.trueBooleanCondition(cantidadCarrito.contains(totalProductos),
					"Se ha agregado producto(s) al carrito correctamente",
					"No se ha agregado producto(s) al carrito correctamente, se esperaba '" + totalProductos + "'", currentEvent);
			
			Thread.sleep(2000);

			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);
			
		} catch (Exception e) {
			GG_Utils.eventFailed(currentEvent, "('" + producto + "' / '" + producto2 + "') " + e.getMessage());
		}
	}//FIN SELECCION DE PRODUCTO
	
	// Verificar carro
	public static void verificarCarrito(String producto1, String producto2, String producto3, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Click en el ícono del carrito
	        WebElement iconoCarritoElement = elementFetch.getWebElement("XPATH", CC_Localizadores.iconoCarrito);
	        wait.until(ExpectedConditions.elementToBeClickable(iconoCarritoElement));
	        GG_Eventos.clickButton(iconoCarritoElement);

	        Thread.sleep(2000);

	        // Obtener productos en el carrito
	        List<WebElement> productosEnCarrito = elementFetch.getListWebElements("XPATH", CC_Localizadores.listaProductosCarrito);
	        wait.until(ExpectedConditions.visibilityOfAllElements(productosEnCarrito));

	        // Validar presencia de productos
	        boolean p1 = producto1 == null || producto1.isEmpty();
	        boolean p2 = producto2 == null || producto2.isEmpty();
	        boolean p3 = producto3 == null || producto3.isEmpty();

	        for (WebElement producto : productosEnCarrito) {
	            String nombre = producto.getText().trim();
	            if (!p1 && nombre.equalsIgnoreCase(producto1)) p1 = true;
	            if (!p2 && nombre.equalsIgnoreCase(producto2)) p2 = true;
	            if (!p3 && nombre.equalsIgnoreCase(producto3)) p3 = true;
	        }

	        boolean todos = p1 && p2 && p3;

	        GG_Validations.trueBooleanCondition(todos,
	            "Todos los productos esperados están en el carrito.",
	            "Faltan productos en el carrito.", currentEvent);
	        
			Thread.sleep(2000);

			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);

	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}//Fin Verificar carrito

	//Cheackout
	public static void CheckoutDatos(String nombre, String apellido, String codigoPostal, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Click en el ícono del carrito
	        WebElement iconoCarritoElement = elementFetch.getWebElement("XPATH", CC_Localizadores.iconoCarrito);
	        wait.until(ExpectedConditions.elementToBeClickable(iconoCarritoElement));
	        GG_Eventos.clickButton(iconoCarritoElement);

	        Thread.sleep(2000);

	        // Click en el botón Checkout
	        WebElement botonCheckoutElement = elementFetch.getWebElement("XPATH", CC_Localizadores.buttonCheckout);
	        wait.until(ExpectedConditions.elementToBeClickable(botonCheckoutElement));
	        GG_Eventos.clickButton(botonCheckoutElement);

	        Thread.sleep(2000);

	        // Ingresar nombre
	        WebElement inputNombre = elementFetch.getWebElement("XPATH", CC_Localizadores.inputFirstName);
	        wait.until(ExpectedConditions.visibilityOf(inputNombre));
	        GG_Eventos.writeOnInput(inputNombre, nombre);

	        // Ingresar apellido
	        WebElement inputApellido = elementFetch.getWebElement("XPATH", CC_Localizadores.inputLastName);
	        wait.until(ExpectedConditions.visibilityOf(inputApellido));
	        GG_Eventos.writeOnInput(inputApellido, apellido);

	        // Ingresar código postal
	        WebElement inputCodigoPostal = elementFetch.getWebElement("XPATH", CC_Localizadores.inputPostalCode);
	        wait.until(ExpectedConditions.visibilityOf(inputCodigoPostal));
	        GG_Eventos.writeOnInput(inputCodigoPostal, codigoPostal);

	        Thread.sleep(1000);

	        // Click en botón Continue
	        WebElement botonContinuar = elementFetch.getWebElement("XPATH", CC_Localizadores.buttonContinue);
	        wait.until(ExpectedConditions.elementToBeClickable(botonContinuar));
	        GG_Eventos.clickButton(botonContinuar);

	        Thread.sleep(2000);

			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);

	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	} //FIN Cheackout
	
//CerrarCompra
	public static void finalizarCompraYLogout(String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Click en botón Finish
	        WebElement botonFinish = elementFetch.getWebElement("XPATH", CC_Localizadores.botonFinish);
	        wait.until(ExpectedConditions.elementToBeClickable(botonFinish));
	        GG_Eventos.clickButton(botonFinish);

	        Thread.sleep(2000);

	        // Click en botón Back Home
	        WebElement botonBackHome = elementFetch.getWebElement("XPATH", CC_Localizadores.botonBackHome);
	        wait.until(ExpectedConditions.elementToBeClickable(botonBackHome));
	        GG_Eventos.clickButton(botonBackHome);

	        Thread.sleep(2000);

	        // Click en menú (si aplica)
	        WebElement botonMenu = elementFetch.getWebElement("XPATH", CC_Localizadores.botonMenu);
	        wait.until(ExpectedConditions.elementToBeClickable(botonMenu));
	        GG_Eventos.clickButton(botonMenu);

	        Thread.sleep(1000);

	        // Click en Logout
	        WebElement botonLogout = elementFetch.getWebElement("XPATH", CC_Localizadores.botonLogout);
	        wait.until(ExpectedConditions.elementToBeClickable(botonLogout));
	        GG_Eventos.clickButton(botonLogout);

	        Thread.sleep(2000);

			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);

	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}//FIN CerrarCompra
	
	//Eliminar Producto
	public static void eliminarProducto(String productoAEliminar, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Lista inicial de productos en el carrito
	        List<WebElement> nombresAntes = elementFetch.getListWebElements("XPATH", "//div[@class='cart_item']//div[@class='inventory_item_name']");
	        int cantidadAntes = nombresAntes.size();

	        // Lista de botones de eliminar
	        List<WebElement> botonesEliminar = elementFetch.getListWebElements("XPATH", "//div[@class='cart_item']//button[contains(@id,'remove')]");

	        boolean eliminado = false;

	        for (int i = 0; i < nombresAntes.size(); i++) {
	            String nombre = nombresAntes.get(i).getText().trim();
	            if (nombre.equalsIgnoreCase(productoAEliminar)) {
	                GG_Utils.outputInfo("-- Eliminando producto: " + nombre);
	                GG_Eventos.clickButton(botonesEliminar.get(i));
	                eliminado = true;
	                break;
	            }
	        }

	        GG_Validations.trueBooleanCondition(eliminado,
	            "Producto eliminado correctamente: '" + productoAEliminar + "'",
	            "No se encontró el producto '" + productoAEliminar + "' para eliminar", currentEvent);

	        Thread.sleep(2000); // esperar a que se actualice la lista

	        // Validar que el producto ya no está en la lista del carrito
	        List<WebElement> nombresDespues = elementFetch.getListWebElements("XPATH", "//div[@class='cart_item']//div[@class='inventory_item_name']");
	        int cantidadDespues = nombresDespues.size();

	        GG_Validations.trueBooleanCondition(
	            cantidadDespues == cantidadAntes - 1,
	            "Cantidad de productos en carrito disminuyó correctamente: " + cantidadDespues,
	            "Cantidad en el carrito no se actualizó correctamente. Antes: " + cantidadAntes + ", Después: " + cantidadDespues,
	            currentEvent
	        );
	        
			Thread.sleep(2000);

			// Screenshot automático al final del paso
			GG_Utils.takeScreenshot(currentEvent);

	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}//FIN Eliminar Producto
	
	

	

	}//FIN PASOS FUNCIONALES


