public class CarroPopular extends Veiculo {
    private boolean arCondicionado;

    public CarroPopular(String marca, double valorMulta, double valorLocacao, int ano, String placa, String modelo, boolean arCondicionado) {
        super(marca, valorMulta, valorLocacao, ano, placa, modelo);
        this.arCondicionado = arCondicionado;
    }

    @Override
    public double calculoValor(int renovacao) {
        if (renovacao <= 1) {
            return getValorLocacao();
        }

        return getValorLocacao() + ((renovacao - 1) * getValorMulta());
    }

    public boolean isArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(boolean arCondicionado) {
        this.arCondicionado = arCondicionado;
    }
}
