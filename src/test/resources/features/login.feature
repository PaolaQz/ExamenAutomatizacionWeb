#language: es
@testfeature
Característica: Login
  Yo, como usuario
  Quiero, tener una opción para iniciar sesión
  Para ver todos los items

  @test
  Escenario: Validación del precio de un producto
    Dado que estoy en la pagina de la tienda qalab.bengs.com/store
    Y me logueo con mi usuario: "paola_s18@outlook.com" y contraseña: "P40l4!!1993"
    Cuando navego a la categoria "Clothes" y subcategoria "Men"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmacion del producto agregado "Hummingbird printed t-shirt"
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra