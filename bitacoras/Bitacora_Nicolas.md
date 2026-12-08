Bitacora Nicolas 041222026
!!!! por definir:
4) Funcion FINALIZADA: sale de la lista de la sala (libera cupo) pero sigue en la BD y mantiene su sala.
   Queda congelada: no puede cambiar de sala, ni vender, ni avanzar. El DAO carga solo las vigentes.
   Historial de finalizadas: por definir.
!!!!!

Pendiente para el siguiente commit: Regla de funcion FINALIZADA.




002B_006:
NICOLAS
a) Se agrego el al label funciones del controller 2 una lista de las funciones de la sala seleccionada.
Para ello se creo el metodo abstracto resumen() en las funciones, y el metodo resumunFunciones() en sala
extra) bc73f89 002b_006_Extra: correcion minima cantidad necesaria para descuento en cotizaciones



001_006:
( b94aa3a 001_006_Modelo_toStrin(),calcularPrecio(), interfaz() ) 
a) toString() y detalle() completados 
b) interfaz basica aplicada
c) calcularValor() implementado

001_005:
(9439e4f)
a) Se soluciono problemas del la relacion 1:N salas:funcion
   Se opto de 4 metodos. Para la creacion de una funcion se usa validar() y this.sala = sala en el constructor del padre
   Y el constructor de los hijos usa al final registrarEnSala() que llama al metodo de paquete sala.registrar()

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