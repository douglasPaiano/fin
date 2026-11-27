package com.douglas.enums;

public enum BancoType implements BaseEnum<String> {

    NUBANK("1","Nubank"),
    BB("2","Banco do Brasil"),
    SICREDI("3","Sicredi");

    private final String id;
    private final String nome;

    BancoType(String id, String nome) {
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
