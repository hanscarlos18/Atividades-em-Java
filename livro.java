public class livro{
    
    String Titulo, Autor, Editora,Genero;
    int Anopub, PagNum;
    
    public void Cadastrar( String Titulo, String Autor, String Editora, String Genero, int Anopub, int PagNum){
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.Editora = Editora;
        this.Genero = Genero;
        this.Anopub = Anopub;
        this.PagNum = PagNum;
    }
    public String classificacao(){
        int AnoAtual = 2026;
        int idade = AnoAtual - Anopub;
        
        if (idade > 500) {
            return "Antigo";
        } else if (idade < 100) {
            return "Moderno";
        } else {
            return "Tradicional";
        }
    }
    public int calcularDiaEmp() {
        if (PagNum <= 50) {
            return 4;
        } else if (PagNum <= 300) {
            return 7;
        } else {
            return 14;
        }
    }
    
}