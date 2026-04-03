public class Autor {
    private String nome;
    private String nacionalidade;
    private String dataNascimento;

    public Autor(String nome, String nacionalidade, String dataNascimento) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.dataNascimento = dataNascimento;
    }

    public void exibirDados() {
        System.out.println("Autor: " + nome);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}