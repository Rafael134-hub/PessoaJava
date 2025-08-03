public enum Cargo{
    APRENDIZ,
    ESTAGIARIO,
    EFETIVO,
    GERENTE;

    @Override
    public String toString(){
        switch (this){
            case APRENDIZ:
                return "Aprendiz";

            case ESTAGIARIO:
                return "Estagiário";

            case EFETIVO:
                return "Efetivo";

            case GERENTE:
                return "Gerente";

            default:
                return super.toString();
        }
    }
}