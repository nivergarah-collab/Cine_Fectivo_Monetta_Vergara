Bitacora Alvaro 041222026
!!!Por definir
1) implementacion de los metodos vacios en cada controller.


pendiente: generar metodos mas espeficios en cada controller.





002b_002:
1) se implemento colores a la view y view2



--------------------------------------------------------------------------------------------------------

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
        



-------------------------------------------------------------------------------------------------

001b: Se soluciono problema de merge.
