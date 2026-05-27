public class CarroLuxo extends Veiculo {
    private int quantidadeAirbag;
    private String tamanhoPortaMala;
    private boolean gps;

    public CarroLuxo(String marca, double valorMulta, double valorLocacao, int ano, String placa, String modelo, int quantidadeAirbag, String tamanhoPortaMala, boolean gps) {
        super(marca, valorMulta, valorLocacao, ano, placa, modelo);
        this.quantidadeAirbag = quantidadeAirbag;
        this.tamanhoPortaMala = tamanhoPortaMala;
        this.gps = gps;
    }

    @Override
    public double calculoValor(int renovacao) {

        if(renovacao <= 5) {

            return getValorLocacao();
        }

        return getValorLocacao()
                + ((renovacao - 5) * getValorMulta());
    }

    public int getQuantidadeAirbag() {
        return quantidadeAirbag;
    }

    public void setQuantidadeAirbag(int quantidadeAirbag) {
        this.quantidadeAirbag = quantidadeAirbag;
    }

    public String getTamanhoPortaMala() {
        return tamanhoPortaMala;
    }

    public void setTamanhoPortaMala(String tamanhoPortaMala) {
        this.tamanhoPortaMala = tamanhoPortaMala;
    }

    public boolean isGps() {
        return gps;
    }

    public void setGps(boolean gps) {
        this.gps = gps;
    }

}
