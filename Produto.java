public class Produto
{
    String nome;
    int codigo, QuantDis;
    double PrecoCusto;
    float Venda;
    
  public Produto(String nome, int codigo, int QuantDis, double PrecoCusto)
  {
      this.nome = nome;
      this.codigo = codigo;
      this.QuantDis = QuantDis;
      this.PrecoCusto = PrecoCusto;
  }
  public double CalculoprecoV(double PercentualLucro){
      return PrecoCusto + ( PrecoCusto * PercentualLucro / 100);
      
  }
  public void RemoveEstoque(int Quantidade){
      if (Quantidade <= QuantDis) {
          QuantDis -= Quantidade;
      } else{
          System.out.println("Estoque nao é suficiente");
      }
  }
  public void AbasteceEstoque(int Quantidade){
      
          QuantDis += Quantidade;
      
  }
}