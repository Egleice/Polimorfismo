public class SUV extends Veiculo {
    private String tamanhoPortaMalas;
    private String tipoTracao;
    private String tipoCombustivel;

    public SUV(String marca, double valorMulta, double valorLocacao, int ano, String placa, String modelo, String tamanhoPortaMalas, String tipoTracao, String tipoCombustivel) {
        super(marca, valorMulta, valorLocacao, ano, placa, modelo);
        this.tamanhoPortaMalas = tamanhoPortaMalas;
        this.tipoTracao = tipoTracao;
        this.tipoCombustivel = tipoCombustivel;
    }

    @Override
    public double calculoValor(int renovacao) {

        if(renovacao <= 3) {

            return getValorLocacao();
        }

        return getValorLocacao() + ((renovacao - 3) * getValorMulta());
    }

    public String getTamanhoPortaMalas() {
        return tamanhoPortaMalas;
    }

    public void setTamanhoPortaMalas(String tamanhoPortaMalas) {
        this.tamanhoPortaMalas = tamanhoPortaMalas;
    }

    public String getTipoTracao() {
        return tipoTracao;
    }

    public void setTipoTracao(String tipoTracao) {
        this.tipoTracao = tipoTracao;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
}
