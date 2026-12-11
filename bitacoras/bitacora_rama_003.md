00
PENDIENTE:
2) Mostrar la informacion completa de una funcion (Y si tambien se crea un segundo label como el de
la vista sala?)



!!!!!!!!!!
PROBLEMA:
    FALTA
     mostrar la informacion completa de una funcion en tiempo real ( para mas interactividad hacer un onHolve? )
     TE DEJA COTIZAR PRODUCTOS FINALIZADOS

!!!!!!!!!!


003_006_N:

a) Se agrega el atributo activa a sala desde el script. 
b) Se modifica DELETE Y SELECT de Dao. La constante DELETE no elimina sala sino que actualiza su estado a inactivo.
    SELECT solo muestra salas activas.
c) Se modifican los controller. OnAvanzarEstado() de MainController, al llegar a FINALIZADA, archiva la 
función con el método nuevo archivarFuncion(): la saca de la sala, la tabla y la cotización. Sigue 
guardada en la base.

003_005_N:
(9d60df7 003_004_N_Limpieza basica controllers)
Limpieza general de codigo (controllers y views). Se eliminaron los onSeleccionarIdioma-Pantalla-Proyeccion del view y sus metodos del controler. Se
elimina leerentero() de 2 parametros del salaController.

003_004_N:
(bdc3873 003_004_N_Orden visual de mensaje de erres en pantalla) 


003_004_N:
Se crea la clase CampoError para poder controlar desde un solo lugar el orden visual
de los mensajes de errores. Se actualizaron los controller con un map que guarde los mensajes
y luego mostramos solo el primero, segun el orden de CampoError.
Para cambiar la prioridad solo se mueve la constante dentro de CampoError.


003_003_N:
(d07773c 003_003_DAO_N_Creacion de la nueva clase validadora y actualizacion de model)
Se agrega una clase nueva que agrupa todas las validaciones. Se actualiza los setters de los modelos
a la nueva clase. 

003_002_N:
( bc7113e 003_002_DAO_N_Revision de comportamiento interactivo ) 
a) Se elimina el bloque de conexion de prueba en controller(s)
b) Se prueba la interfaz y se dejan anotaciones de su comportamiento


003_001_N:
a) Transcripcion modelo mascotas traspuesto a cine_efectivo. 