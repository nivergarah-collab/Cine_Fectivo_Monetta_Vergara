1) No se puede cambiar el tipo de una funcion ya creada.
2) setEstado de Funcion solo se puede usar en (1) Dao para recuperar el estado guardado en la BD 
   y en (2) el controlador para desaser un cambio si falla el guardado, cualquier otro uso queda prohibido. 
   Usar avanzarEstado() en su lugar. 
3) revisar apuntes de finalizadas