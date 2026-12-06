Bitacora Nicolas 041222026
!!!! por definir:
3) definir todos los toString.
4) Una finalizada debe liberar el espacio de la Sala. evaluar si guardar el nombre guardarla como registro en la bd
5) realmente queremos que una funcion tenga que tener Sala NOT NULL?
!!!!!

Pendiente para el siguiente commit: toString (Sala, Funcion), paraProyectar/paraFinalizar, regla de funcion
FINALIZADA, calculador de precios, interfaz.



001_005:
a) Se soluciono problemas del la relacion 1:N salas:funcion
   Se opto de 4 metodos. Para la creacion de una funcion se usa validar() y this.sala = sala en el constructor del padre
   Y el constructor de los hijos usa al final registrarEnSala() que llame al metodo de paquete sala.registrar()

  Fuera la creacion de instancia, agregarFuncion() delega su trabajo a setSala().

b) FuncioneHijas: Se agregaron las validaciones a setNumeroEntradasVendidas y  setSala()
c) Sala: setCapacidad y setpantalla  no dejan lanzan error en caso de que no se halla contradiccion con sus funciones.
d) Coidgo de sala ahora es auto incremental. getCodigo() loa arma. Se elimino set codigo.




001_004:
(ed6df87    001_004_Modelo_Sala Base mas problemas en agregarFuncion, esperando consejo profesor)
a) Se crearon los metodos setter de sala. Se agrega a los atributos la lista de funciones. 
b) Se encontraron problemas al crear agregarFuncion y setSala. Se espera respuesta del profesor


extra: se refactorizaron los nombrea atributos a camelCase

001_003:
(d4cb262 Bitacora con profesor prueba merge)

a)Agregados las validaciones basicas a funcion
b)Agregados validaciones parciales en funcion regular y popular. 

001_002:
( 043ba56 "001_002_Modelos_EnumsCompletados" ) 
a) Agrego enum.programado al constructor de funcion. Ya no se entregara como parametro,
sino que por defecto toda funcion entra con estado programado. 

b) Guardado de ENUMS en BD:
toString(): FormatoProyeccion 
name(): EstadoFuncion, Idioma, TipoPantalla, TipoSala

c) Se completa el codigo interno de los enum
//////*
NOTA IMPORTANTISISISIMA
java
EstadoFuncion e = EstadoFuncion.EN_CURSO;
System.out.println(e);          // EN_CURSO
System.out.println(e.name());   // EN_CURSO

En la versión simple, toString() y name() dan lo mismo. Se separan solo cuando sobrescribes toString(): 
entonces toString() devuelve "En curso" y name() sigue devolviendo "EN_CURSO", 
porque name() no se puede sobrescribir.

Por eso, al guardar en la base se usa siempre name().

*//////


--------------------------------------------------------------

001_001:
Base de proyecto.