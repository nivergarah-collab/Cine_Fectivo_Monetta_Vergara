



--Sala
(X) La capacidad de una sala debe estar entre 20 y 250.










-- Funcion
(OK) La duración debe estar entre 60 y 240 minutos;
(OK) el número de entradas vendidas no puede ser mayor a la capacidad de la sala. (validacion formato basico)

situacion: revisado en general. dudas en el metodo auxiliar y en las validaciones de sala idioma y estado funcion.


--Funcion Popular
(OK) Los días en cartelera no pueden ser menores a 14 ni mayores a 60.

--Funcion regular
(OK) Para tener entrada promocionales no puede ser menor a 0 ni mayor a 5 y se descuentas de la capacidad de la sala.



--General
(X) Los campos obligatorios no podrán quedar vacíos.  


-- Extra
(X) Límite por entidad relacionada: máximo de 8 funciones asociadas a una misma
sala.

(X) El estado solo puede avanzar de programada a en curso, y de en
curso a finalizada, sin saltos intermedios ni retrocesos.




-- Listo y Obvio

(OK) El formato, el idioma, tipoPantalla y el estado usarán listas cerradas.
() Ante un dato inválido, la interfaz indicará el campo y qué corregir, sin registrar el cambio.






-------
--NO VALIDADOS EXTRA

-- Funcion
entradasRestantes (hace falta validar?)