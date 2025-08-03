public enum TipoSanguineo {
    O_POSITIVO,
    O_NEGATIVO,
    A_POSITIVO,
    A_NEGATIVO,
    B_POSITIVO,
    B_NEGATIVO,
    AB_POSITIVO,
    AB_NEGATIVO;

    @Override
    public String toString(){
        switch (this){
            case A_POSITIVO:
                return "A positivo";

            case A_NEGATIVO:
                return "A negativo";

            case O_POSITIVO:
                return "O positivo";

            case O_NEGATIVO:
                return "O negativo";

            case B_POSITIVO:
                return "B positivo";

            case B_NEGATIVO:
                return "B negativo";

            case AB_POSITIVO:
                return "AB positivo";

            case AB_NEGATIVO:
                return "AB negativo";

            default:
                return super.toString();
        }
    }
}