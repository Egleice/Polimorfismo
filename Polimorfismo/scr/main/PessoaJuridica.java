public class PessoaJuridica extends Pessoa {
    private String cnpj;
    private String nomeDoRepresetante;

    public PessoaJuridica(String nome, String telefone, String endereco, String cnpj, String nomeDoRepresetante) {
        super(nome, telefone, endereco);
        this.cnpj = cnpj;
        this.nomeDoRepresetante = nomeDoRepresetante;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeDoRepresetante() {
        return nomeDoRepresetante;
    }

    public void setNomeDoRepresetante(String nomeDoRepresetante) {
        this.nomeDoRepresetante = nomeDoRepresetante;
    }
}
