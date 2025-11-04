package ar.centro8.banco;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
// evita crear anotacion de cada funcion por separado
// getter,setter,toString.
@AllArgsConstructor
// genera constructor completo

// clase abstract no puede crear objetos, este tipo de clase
// sirve como molde o plantillas para otra

public abstract class Cliente {
    private int numeroCliente;
}

/*
 * Private es un nivel de acceso restringido, solo accesible a la
 * clase que la esta definiendo. Es utilizada para declarar miembros
 * que solo deben ser utlizados por la misma clase.
 * 
 */