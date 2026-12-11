package academia.dao;

import academia.excecao.AcademiaException;

import java.util.List;

public interface Crud<T> {

    void inserir(T objeto) throws AcademiaException;

    void atualizar(T objeto) throws AcademiaException;

    void excluir(int id) throws AcademiaException;

    T buscarPorId(int id) throws AcademiaException;

    List<T> listar() throws AcademiaException;
}
