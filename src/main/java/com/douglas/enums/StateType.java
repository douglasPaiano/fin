package com.douglas.enums;

public enum StateType implements BaseEnum<String> {

    SIM("S","Sim"),
    NAO("N","Não");

    private final String id;
    private final String nome;
    
    private StateType(String id, String nome) {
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
