/**
 * 
 */
package br.com.juan.dao;

import br.com.juan.dao.generic.GenericDAO;
import br.com.juan.domain.Cliente;


public class ClienteDAO extends GenericDAO<Cliente, Long> implements IClienteDAO {

	public ClienteDAO() {
		super(Cliente.class);
	}

}
