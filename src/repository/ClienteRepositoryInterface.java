package repository;

import model.Cliente;

import java.sql.SQLException;
import java.util.List;

/** Contrato com as operações de banco de Cliente. */
public interface ClienteRepositoryInterface {

    void salvar(Cliente cliente) throws SQLException;

    List<Cliente> listar() throws SQLException;

    /** Retorna true se excluiu, false se o id não existia. */
    boolean deletar(int id) throws SQLException;
}
