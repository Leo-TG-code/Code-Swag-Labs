package main.java.pageObjects;
//Dentro de esta clase se almacenaran todos los localizadores que se ocuparan.
public interface CC_Localizadores {


	//Login
	String inputUsuario = "//*[@id=\"user-name\"]"; //XPATH
	String inputContrasena = "//*[@id=\"password\"]"; //XPATH
	String buttonIniciarSesion = "//*[@id=\"login-button\"]"; //XPATH
	
	//Lista de Productos
	String labelPaginaProductos = "//*[@id=\"header_container\"]/div[2]/span";
	String buttonAgregarCarro = "//html/body/div/div/div/div[2]/div/div/div/div[0]/div[2]/div[2]/button";
	String buttonCarroCompras = "//*[@id=\"shopping_cart_container\"]/a";
	String labelNumeroCarrito = "//*[@id=\"shopping_cart_container\"]/a/span";
	String listProductos = "//html/body/div/div/div/div[2]/div/div/div/div/div/div/a/div";
	
	//Carro
	String iconoCarrito = "//a[@class='shopping_cart_link']";
	String listaProductosCarrito = "//div[@class='cart_item']//div[@class='inventory_item_name']";
	
	//Checkout
	String buttonCheckout = "//button[@id='checkout']";
	String inputFirstName = "//input[@id='first-name']";
	String inputLastName = "//input[@id='last-name']";
	String inputPostalCode = "//input[@id='postal-code']";
	String buttonContinue = "//input[@id='continue']"; 
	
	//Finalizar y cerrar

    // Botón "Finish" 
    String botonFinish = "//button[@id='finish']";

    // Botón "Back Home" 
    String botonBackHome = "//button[@id='back-to-products']";

    // Botón del menú lateral (≡)
    String botonMenu = "//button[@id='react-burger-menu-btn']";

    // Opción "Logout" dentro del menú
    String botonLogout = "//a[@id='logout_sidebar_link']";
    
   // Mensaje de error en login
    String mensajeError = "//*[@data-test='error']"; // XPATH
    
    
    
    




}