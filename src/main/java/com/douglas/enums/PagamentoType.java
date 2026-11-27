package com.douglas.enums;

public enum PagamentoType implements BaseEnum<String> {

    DEBITO("D", "Débito"),
    CREDITO("C", "Crédito"),
    PARCELADO("P", "Parcelado");

    private final String id;
    private final String nome;

    private PagamentoType(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

}
