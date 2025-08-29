# language: es

@HistoriaDeUsuario
Característica: Descargar documento de “Contrato Único de Productos y Servicios Bancarios”.
  Yo como usuario
  quiero ingresar a la página web de Banistmo
  para acceder a la sección Cuenta de ahorro comercial
  y visualizar  el documento "Contrato Único de Productos y Servicios Bancarios".

  @Escenario1:
  Escenario: visualizar documento de contrato único de productos y servicios bancarios
    Dado ingreso a la pagina web de banistmo
    Cuando accedo a la sección de Cuenta de ahorro comercial
    Entonces verifico que el documento sea el correcto