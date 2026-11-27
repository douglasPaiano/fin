package com.douglas.enums;

public enum ActiveType implements BaseEnum<String> {

    Y("Y", "yes"),
    N("N", "no");

    private final String id;
    private final String nome;

    ActiveType(String id, String nome) {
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
