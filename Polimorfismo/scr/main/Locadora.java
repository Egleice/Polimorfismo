import java.util.List;

public class Locadora {
    private String nome;
    private String endereco;
    private String telefone;
    private List<Veiculo> veiculosDisponiveis;
    private List<Pessoa> clientes;
    private List<Locacao> locacoes;

    public Locadora(String nome, String endereco, String telefone, List<Pessoa> clientes, List<Veiculo> veiculosDisponiveis, List<Locacao> locacoes) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.clientes = clientes;
        this.veiculosDisponiveis = veiculosDisponiveis;
        this.locacoes = locacoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Veiculo> getVeiculosDisponiveis() {
        return veiculosDisponiveis;
    }

    public void setVeiculosDisponiveis(List<Veiculo> veiculosDisponiveis) {
        this.veiculosDisponiveis = veiculosDisponiveis;
    }

    public List<Pessoa> getClientes() {
        return clientes;
    }

    public void setClientes(List<Pessoa> clientes) {
        this.clientes = clientes;
    }

    public List<Locacao> getLocacoes() {
        return locacoes;
    }

    public void setLocacoes(List<Locacao> locacoes) {
        this.locacoes = locacoes;
    }
}
