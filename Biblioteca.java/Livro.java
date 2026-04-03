public class Livro {
    private String titulo;
    private int anoPublicacao;
    private String isbn;
    private Autor autor;
    private Editora editora;

    public Livro(String titulo, int anoPublicacao, String isbn, Autor autor, Editora editora) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
        this.autor = autor;
        this.editora = editora;
    }

    public void exibirDados() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano: " + anoPublicacao);
        System.out.println("ISBN: " + isbn);
        
        autor.exibirDados();
        editora.exibirDados();
    }
}