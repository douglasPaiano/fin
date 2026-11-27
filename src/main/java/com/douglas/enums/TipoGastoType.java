package com.douglas.enums;

public enum TipoGastoType implements BaseEnum<String> {

    INVESTIMENTO("I", "Investimento"),
    CONSUMO("C", "Consumo");

    private final String id;
    private final String nome;

    private TipoGastoType(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getId() {
        return id;
    }

}
