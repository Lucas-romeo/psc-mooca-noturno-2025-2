import javax.swing.JOptionPane;

public class Calculadora {

     public Calculadora(){
        modelo= "123";           
        JOptionPane.showMessageDialog(null,"calculadora Simples", + modelo);

        }
    public double soma(double a, double b){
        double resultado;
        resultado = a + b ;
        return resultado;
        
        
    }   
        public double soma(double a, double b,double c){
        double resultado;
        resultado = a + b+ c;
        return resultado;
    }

     public double subtracao(double a, double b){
        double resultado;
        resultado = a - b ;
        return resultado;
        
    }

    public double multiplicacao(double a, double b){
        double resultado;
        resultado = a * b ;
        return resultado;
        
    }

    public double divisao(double a, double b){
        double resultado;
        resultado = a / b ;
        return resultado;
        
    }



    
}
