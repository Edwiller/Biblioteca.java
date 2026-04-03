public class Main {
    public static void main(String[] args) {
        Autor autor = new Autor("Machado de Assis", "Brasileiro", "1839");
        Editora editora = new Editora("Editora Brasil", "São Paulo", "123456789");

        Livro livro = new Livro("Dom Casmurro", 1899, "123-456", autor, editora);

        livro.exibirDados();
    }
}   