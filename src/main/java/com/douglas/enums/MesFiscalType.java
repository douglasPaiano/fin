package com.douglas.enums;

public enum MesFiscalType implements BaseEnum<Integer> {

    janFev(1, "Janeiro - Fevereiro"),
    fevMar(2, "Fevereiro - Março"),
    marAbr(3, "Março - Abril"),
    abrMai(4, "Abril - Maio"),    
    maijun(5, "Maio - Junho"),
    junJul(6, "Junho - Julho"),
    julAgo(7, "Julho - Agosto"),
    agoSet(8, "Agosto - Setembro"),
    setOut(9, "Setembro - Outubro"),
    outNov(10, "Outubro - Novembro"),
    novDez(11, "Novembro - Dezembro"),
    dezJan(12, "Dezembro - Janeiro");

    private final Integer id;
    private final String nome;

    MesFiscalType(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public static MesFiscalType fromId(Integer id) {
        for (MesFiscalType mes : values()) {
            if (mes.getId().equals(id)) {
                return mes;
            }
        }
        throw new IllegalArgumentException("Mês fiscal inválido: " + id);
    }

}
