public class Livro {
    public String titulo;
    public int anoPublicacao;
    public Autor autor;

    Livro(String titulo, int anoPublicacao, Autor autor){
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
    }

    @Override
    public String toString(){
        return "Título: " + titulo +
                "\nAno de publicação: " + anoPublicacao +
                "\nNome do " + autor;
    }
}
