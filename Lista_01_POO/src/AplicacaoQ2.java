public class AplicacaoQ2 {
    public static void main(String[] args){
        Autor autor1 = new Autor("Mariana", "Brasileira");
        Livro livro1 = new Livro("Harry potter", 2010, autor1);

        Autor autor2 = new Autor("Machado de Assis", "Brasileiro");
        Livro livro2 = new Livro("Dom casmurro", 1889, autor2);

        System.out.println(livro1);
        System.out.println();
        System.out.println(livro2);
    }
}
