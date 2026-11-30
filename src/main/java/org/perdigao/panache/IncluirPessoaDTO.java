package org.perdigao.panache;

public class IncluirPessoaDTO {
   private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Pessoa.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Pessoa.Tipo tipo) {
        this.tipo = tipo;
    }

    private Pessoa.Tipo tipo;
}
