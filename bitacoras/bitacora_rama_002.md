




002B_008:
ALVARO

2) se creo un nuevo boton y metodo para solo seleccionar un elemento de la tabla cotizacion y se elimine
   1 por 1.
   nuevo metodo creado (onBorrarElementoCotizacion())(esta al final del MainController)

1) en el metodo editar se incorpora un nuevo if el cual implementa que si una funcion esta finalizada no debe editarse.
   if (seleccionada.getEstado() == EstadoFuncion.FINALIZADA) {
   setAlerta("No se puede editar una funcion que ya esta finalizada.", true);
   return;


002B_007:
ALVARO

2) se renombra la clase de Controller a MainController, de Controller2 a SalaController,
   de view a  main-view y view2 a sala-view.

1) se cambiaron colores de botones "GUARDAR" (de rojo paso a azul),"EDITAR" (de azul paso a gris),
   "COTIZAR" (de rojo pasa a azul) para mantener un solo formato.



----------------------------------------------------------------------------------------------------------

002B_006:
NICOLAS
a) Se agrego el al label funciones del controller 2 una lista de las funciones de la sala seleccionada. 
Para ello se creo el metodo abstracto resumen() en las funciones, y el metodo resumunFunciones() en sala
extra) bc73f89 002b_006_Extra: correcion minima cantidad necesaria para descuento en cotizaciones





002B_005: implementacion Controller2
5) Finalmente, onEditarSala() carga los datos de la fila seleccionada
   en el formulario y activa salaEditando, onEliminarSala() impide borrar salas que aún
   tengan funciones asociadas y quita de Controller.SALAS las que estén libres, y
   volverAVista1(...) navega de vuelta a view.fxml manejando posibles errores de carga
   con IOException.


4) En onGuardarSala(), se incorporó la validación de selecciones nulas con requerirSeleccion(...)
   para TipoPantalla y TipoSala antes de crear una nueva Sala o editar la existente. Al editar una
   sala ya creada, se guarda un respaldo previo de sus atributos (nombre, capacidad, pantalla y
   tipoSala) para restaurarlos si algún setter lanza IllegalArgumentException, y luego se refresca
   salaTable.

3) Para el manejo del formulario y validaciones, se implementaron setAlerta(...) y limpiarAlerta()
   para alternar estilos visuales de error y éxito, leerEntero(...) para validar campos numéricos
   obligatorios como la capacidad, actualizarModoFormulario() para cambiar entre modo creación
   ("Guardar" / "Limpiar") y modo edición ("Actualizar" / "Cancelar") según salaEditando, y
   limpiarFormularioSinBorrarAlerta() para restablecer campos y selección sin ocultar el
   mensaje resultante.


2) En initialize(), se cargaron los ChoiceBox tipados tipoPantallaChoice y tipoSalaChoice
   directamente con TipoPantalla.values() y TipoSala.values(), se configuró la
   alerta oculta (alertaSalaLabel) con ajuste de línea y se enlazaron las
   columnas de salaTable (nombre, capacidad, pantalla, tipo de sala y cantidad de funciones asociadas) a
   Controller.SALAS. También se agregó un listener en la selección de la tabla para actualizar
   el resumen de funciones mostradas en funcionLabel.



1) Controller2.java se estructuró como el controlador de la vista de salas (view2.fxml),
   trabajando sobre la lista compartida en memoria Controller.SALAS y apoyándose en
   Controller.inicializarDatosEjemplo() y Controller.generarIdSala() para mantener los
   datos sincronizados con la vista principal de funciones.

   

002B_004: implementacion en controller


8) Como cierre de esta etapa, funcionEditando, el respaldo previo en la edición y
   resolverEnum(...) se conservan para la integración con el DAO, mientras que
   las listas estáticas en memoria (SALAS, FUNCIONES, COTIZACION), los contadores de ID y inicializarDatosEjemplo()
   quedan pendientes de reemplazar o ajustar cuando se conecte la persistencia.

7) Al compilar, surgieron errores de tipos incompatibles porque en el modelo los getters devolvían
   String mientras que el controlador esperaba los tipos enum. En Funcion.java se cambió el tipo de retorno
   de getIdioma() de String a Idioma, y en FuncionPopular.java se cambiaron getFormato() y getTipoPantalla() de
   String a FormatoProyeccion y TipoPantalla, respectivamente.


6) Luego se incorporó el método auxiliar resolverEnum(...) para convertir valores entrantes —ya sea que lleguen
   como enum o como texto— hacia la constante enum correspondiente. Esto se aplicó tanto en onEditarFuncion() al
   cargar los datos de la función seleccionada en el formulario como en actualizarFuncionEditando(...)
   al guardar el respaldo previo de los campos antes de modificar un objeto en memoria.

5) Para ordenar los tipos de datos, se tiparon idiomaChoice, proyeccionChoice y pantallaChoice directamente con sus respectivos
   enum (Idioma, FormatoProyeccion y TipoPantalla) y se cargaron con .values(). También se añadió el método auxiliar
   requerirSeleccion(...) para validar que no queden selecciones nulas antes de crear o actualizar una función,
   lanzando un mensaje de error controlado con IllegalArgumentException en lugar de dejar que ocurra una NullPointerException.


4) Al revisar Controller.java por primera vez, se detectó que al final de la clase faltaba la llave de cierre },
   lo que impedía compilar. Además, los controles idiomaChoice, proyeccionChoice y pantallaChoice estaban declarados como ChoiceBox<String> y
   se llenaban en initialize() usando Arrays.toString(...), lo que generaba un único texto con corchetes en vez de listar cada opción y
   provocaba fallos al leer o guardar valores.

3) se genero un inisializador de ejemplos ya que no esta incorporado el dao (borrar una vez echo)

2) se implementa temporalmente el uso de memoria interna supliendo la falta de Dao

1) Se genera estilo de alerta con un private static final



002b_003:
1) se implemento colores a la view y view2




-----------------------------------------------------------------------



002b_002:
( 554633d 002b_002_Controller_N_Normalizacion id, remplazo choice estado, re escritura controller con metodos vacios ) 
 Revision de Nicolas
a) view y view2: ids normalizados (nombre + tipo, con la entidad cuando se repite: guardarFuncionButton / guardarSalaButton), todos los botones con id y onAction, y campos nuevos para poder crear una funcion.
b) Estado: el estadoChoice se reemplazo por estadoLabel + avanzarEstadoButton (se habilita con paraProyectar() / paraFinalizar()). Solo avanzarEstado() cambia el estado.
c) Controller y Controller2 reescritos con los ids nuevos y los metodos vacios.
Por definir: reglas de edicion segun estado (tipo bloqueado al editar, FINALIZADA congelada, que se edita en EN_CURSO).




002b_001:
1) se implemento todo el formato de la view y view2 y se termino ese proceso.

2) se asigno los botones y acciones de cada view.

3) se implementaron los metodos de ejecucion de cada view (se dejaron vacios)

4) solo el metodo que se finalizo fue el pasar pestaña.
   private void irAVista2(ActionEvent event) throws IOException {
   Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view2.fxml"));
   Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
   stage.setScene(new Scene(root));
   stage.show();
        


