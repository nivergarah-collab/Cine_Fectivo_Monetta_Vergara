Bitacora Nicolas 041222026
!!!! por definir: 
1) la lista de funciones de una sala entra al sql ? Rp: No ?  la funcion en si ya trae la sala, basta con hacer joins
select funcion right join sala  
2) si se elimina o no el codigo o nombre de la sala, por un ID compuesto autoincremetal
3) definir todos los toString. revisar si hay que definir los equal
4) IMPORTANTE:Al momento de crear cualquier sala hay que llamar igual mente a sala.agregarFuncion()
!!!!!




001_004
a) Se crearon los metodos setter de sala. Se agrega a los atributos la lista de funciones. 
b) 


extra: se refactorizaron los nombrea atributos a camelCase

001_003:S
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