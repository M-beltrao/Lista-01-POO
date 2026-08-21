public class Main {
    public static void main(String[] args){
        Filme filme = new Filme("interestelar", "Ficção cientifica", 2014);
        Filme filme2 = new Filme("Toy Story", "Animação", 1995);

        System.out.println("Título: " + filme.titulo + " \nGênero: " + filme.genero + " \nAno de lançamento: " + filme.anoLancamento);
        System.out.println();
        System.out.println("Titulo: " + filme2.titulo + " \nGênero: " + filme2.genero + " \nAno de laçamento: " + filme2.anoLancamento);
    }
}