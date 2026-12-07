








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
        


