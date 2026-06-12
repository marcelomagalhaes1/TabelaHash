public class AlunoHashTable {

    private static class No {
        String chave;
        Aluno  aluno;
        No     proximo;

        No(String chave, Aluno aluno) {
            this.chave = chave;
            this.aluno = aluno;
        }
    }

    private No[] tabela;
    private int tamanho;
    private static final double FATOR_DE_CARGA = 0.75;
    private static final int CAPACIDADE_INICIAL = 16;

    public AlunoHashTable() {
        tabela  = new No[CAPACIDADE_INICIAL];
        tamanho = 0;
    }

    private String montarChave(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    private int funcaoHash(String chave, int tamanhoTabela) {
        long hash = 0;
        for (int i = 0; i < chave.length(); i++) {
            hash = hash + chave.charAt(i);
        }
        return (int) (Math.abs(hash) % tamanhoTabela);
    }

    private void redimensionar() {
        No[] tabelaAntiga = tabela;
        tabela  = new No[tabelaAntiga.length * 2];
        tamanho = 0;

        for (No cabeca : tabelaAntiga) {
            No atual = cabeca;
            while (atual != null) {
                int indice     = funcaoHash(atual.chave, tabela.length);
                No  novoNo     = new No(atual.chave, atual.aluno);
                novoNo.proximo = tabela[indice];
                tabela[indice] = novoNo;
                tamanho++;
                atual = atual.proximo;
            }
        }
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        String chave  = montarChave(nome, curso, idade);
        int    indice = funcaoHash(chave, tabela.length);
        No     atual  = tabela[indice];

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                atual.aluno = aluno;
                return;
            }
            atual = atual.proximo;
        }

        No novoNo      = new No(chave, aluno);
        novoNo.proximo = tabela[indice];
        tabela[indice] = novoNo;
        tamanho++;

        if (tamanho > tabela.length * FATOR_DE_CARGA) {
            redimensionar();
        }
    }

    public Aluno get(String nome, String curso, int idade) {
        String chave  = montarChave(nome, curso, idade);
        int    indice = funcaoHash(chave, tabela.length);
        No     atual  = tabela[indice];

        while (atual != null) {
            if (atual.chave.equals(chave)) return atual.aluno;
            atual = atual.proximo;
        }
        return null;
    }

    public boolean remove(String nome, String curso, int idade) {
        String chave    = montarChave(nome, curso, idade);
        int    indice   = funcaoHash(chave, tabela.length);
        No     atual    = tabela[indice];
        No     anterior = null;

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                if (anterior == null) tabela[indice]    = atual.proximo;
                else                  anterior.proximo  = atual.proximo;
                tamanho--;
                return true;
            }
            anterior = atual;
            atual    = atual.proximo;
        }
        return false;
    }

    public boolean containsKey(String nome, String curso, int idade) {
        return get(nome, curso, idade) != null;
    }

    public int size() {
        return tamanho;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public void clear() {
        tabela  = new No[CAPACIDADE_INICIAL];
        tamanho = 0;
    }
}
