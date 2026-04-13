package service;

public interface BookListTAD {
    // inserção e alteração.
    void addBook(int ID);
    void atualizarID(int antigoID, int novoID);

    // remoção.
    boolean removerBook(int ID);
    boolean removerPorPosicao(int posicao);
    boolean limparListaBook();

    // consultar.
    boolean buscaBook(int ID);
    int obterBookPorPosicao(int ID);
    int totalBook();

    // verificação.
    boolean estaCheia();
    boolean verificarExistencia(int ID);
}
