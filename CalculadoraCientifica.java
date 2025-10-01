import javax.swing.JOptionPane;

public class CalculadoraCientifica extends Calculadora {
    public CalculadoraCientifica(){

         JOptionPane.showMessageDialog(null,"calculadora Cientifica");
    }
    public void mensagem(){
    super.soma(3,2);
    }
    public void subtracao(){

    }
    public double subtracao(double a, double b){
    double resultado = a - b;
    return resultado;}
}
