import javax.swing.JOptionPane;

    public class TesteCalculadora extends Calculadora{
    
        public static void main(String[] args) {
            Calculadora calc = new Calculadora();
            CalculadoraCientifica cc = new CalculadoraCientifica();
            int op = Integer.parseInt(JOptionPane.showInputDialog("1-soma(2numero)\n2-soma (3numeros)\n3-subtracação\n4-multiplicação\n5-Divisão"));
            double operando1 = Double.parseDouble(JOptionPane.showInputDialog("qual o primeiro numero"));
            double operando2 = Double.parseDouble(JOptionPane.showInputDialog("qual o segundo numero"));
            double operando3 = Double.parseDouble(JOptionPane.showInputDialog("qual o segundo numero"));
            double resultado = 0;

            if(op == 1) {
                resultado =calc.soma (operando1, operando2);
                JOptionPane.showMessageDialog(null, "resultado da soma é: " + resultado);
            } else if(op == 2) {
                    resultado =calc.soma (operando1, operando2, operando3);
                    JOptionPane.showMessageDialog(null, "resultado da soma é: " + resultado);
                }else if(op == 3) 
                    resultado =calc.subtracao(operando1, operando2);
                    JOptionPane.showMessageDialog(null,"resultado da Subtração é: " + resultado);
                 if(op == 4) {
                        resultado =calc.multiplicacao(operando1, operando2);
                        JOptionPane.showMessageDialog(null, "resultado da multiplicação é: " + resultado);
                    
                }else if(op == 5) {
                        resultado =calc.divisao(operando1, operando2);
                        JOptionPane.showMessageDialog(null,"resultado da soma é: " + resultado);
                    }else{
                        JOptionPane.showMessageDialog(null,"invalido");
                    }
            }
        }

