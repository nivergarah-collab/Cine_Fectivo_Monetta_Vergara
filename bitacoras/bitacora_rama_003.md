00
PENDIENTE:
1) Revisar operaciones sobre salas (eliminar) y funciones estado finalizado.
2) Mostrar la informacion completa de una funcion (Y si tambien se crea un segundo label como el de
la vista sala?)



!!!!!!!!!!
PROBLEMA:
    FALTA
     mostrar la informacion completa de una funcion en tiempo real ( para mas interactividad hacer un onHolve? )
     TE DEJA COTIZAR PRODUCTOS FINALIZADOS

    REGLAS:
    a) Los errorres siempre deben estar agrupados por boton
    b) Deben seguir un orden segun el camino visual por la interfaz
            nombre tipo sala idioma duracion entradas   
                                 formato proyeccion     tiempo en pantalla  dias en cartelera
                                 entradas promocionales 
            
            nombre capacidad tipo pantalla tipo sala 

!!!!!!!!!!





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