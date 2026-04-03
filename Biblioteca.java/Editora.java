public class Editora {
    private String nome;
    private String cidade;
    private String cnpj;

    public Editora(String nome, String cidade, String cnpj) {
        this.nome = nome;
        this.cidade = cidade;
        this.cnpj = cnpj;
    }

    public void exibirDados() {
        System.out.println("Editora: " + nome);
        System.out.println("Cidade: " + cidade);
        System.out.println("CNPJ: " + cnpj);
    }
}