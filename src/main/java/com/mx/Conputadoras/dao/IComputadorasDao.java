package com.mx.Conputadoras.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;



import com.mx.Conputadoras.dominio.Computadoras;
//Esta anotacion indica que esta interface es la responsable de acceder a la bd
@Repository
public interface IComputadorasDao extends CrudRepository<Computadoras, Integer> {

}


