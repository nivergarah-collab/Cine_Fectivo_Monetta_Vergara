
PENDIENTE:
1) Agrupar errores del mismo objeto/atributo y ordenar segun apreciacion de vista.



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

    ORDEN DE LECTURA ERRORES:
        
        REGULAR
        1)TIPO FUNCION - regular
        2)SALA
        3)IDIOMA
        4)DURACION ((Si duracion es null aparece despues de idioma, es letra o es espacio vacio(diferente a letra), si es error de limite o de letra se posterga))
        5)Entradas ((Si entradas vendidas es null aparece despues de idioma, es letra o es espacio vacio(diferente a letra), si es error de limite o de letra se posterga
        6)Entradas promocionales ((Si entradas promopcionales es null aparece despues de idioma, es letra o es espacio vacio(diferente a letra), si aparece positivo manda error, 0 o negativo permite de momento))
        7)Nombre
        8)Rango duracion
        9)Rango entrada vendidas
        10)-Entradas promocionales numero entero giganter dice que no es un numero valido
          negativo manda error de negativos
          5 lo acepto  
        
        POPULAR
        1)TIPO FUNCION - popular
        2)SALA
        3)IDIOMA
        4)Duracion -1 paso
        5)Entradas Vendidas
        6)TIPO PANTALLA
        8)TITULO
        9)rango duracion
        10)rango nentradas 
        11)rango dias en cartelera
        

        SALA
        1)capacidad -1 paso
        2)TIPO PANTALLA 
        3)tipo sala   
        4)nombre
        5)rango capacidad
        


        Si esta:
            el que no se pueda editar funcion finalizada
            la funcion finalizada desaparece de la lista al reabrir 
!!!!!!!!!!


003_002_N:
( bc7113e 003_002_DAO_N_Revision de comportamiento interactivo ) 
a) Se elimina el bloque de conexion de prueba en controller(s)
b) Se prueba la interfaz y se dejan anotaciones de su comportamiento


003_001_N:
a) Transcripcion modelo mascotas traspuesto a cine_efectivo. 