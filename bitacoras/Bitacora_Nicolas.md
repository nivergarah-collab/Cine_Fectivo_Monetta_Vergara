Bitacora Nicolas 041222026




001_003:


a)Agregados las validaciones basicas a funcion
b)Agregados validaciones parciales en funcion regular y popular. 
  !!! necesario resolver problema con:

    setNumero_Entradas_Vendidas() // Funcion regular
    setSala() // Ambas hijas ( problemas con el constructor y la doble validacion) 
    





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