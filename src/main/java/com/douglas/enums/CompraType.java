package com.douglas.enums;

public enum CompraType implements BaseEnum<String> {

    PROPRIA("P", "Pessoal"),
    TERCEIROS("T", "Terceiros");

    private final String id;
    private final String nome;

    private CompraType(String id, String nome) {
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
