
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author André P. Alvarenga
 */
                 import javax.swing.JOptionPane;
             public class SistemaBanco {
         public static void main(String[] args) {
           String numero1Texto = JOptionPane.showInputDialog ("Digite o número da Conta Corrente( 1 ):");
          int numero1 =  Integer.parseInt(numero1Texto);
          String titular1 = JOptionPane.showInputDialog("Digite o titular da Conta Corrente ( Ana) :");
              String  taxaTexto = JOptionPane.showInputDialog ("Digite a taxa de manutenção( 15):");
                double taxa = Double.parseDouble(taxaTexto);
         ContaCorrente c1 = new ContaCorrente(numero1, titular1, taxa);
          String numero2Texto =  JOptionPane.showInputDialog("Digite o número da Conta Poupança ( 2 ):");
          int numero2 = Integer.parseInt(numero2Texto);
           String titular2 = JOptionPane.showInputDialog("Digite o titular da Conta Poupança (  Bruno ):");
          String jurosTexto = JOptionPane.showInputDialog("Digite a taxa de juros (1% ):");
         double juros =  Double.parseDouble(jurosTexto);
           ContaPoupanca  c2 = new ContaPoupanca(numero2, titular2, juros);
         String deposito1Texto = JOptionPane.showInputDialog("Digite o valor do depósito da Conta Corrente ( 100):");
           double deposito1  = Double.parseDouble(deposito1Texto);
          c1.depositar(deposito1);
          String deposito2Texto  = JOptionPane.showInputDialog("Digite o valor do depósito da Conta Poupança ( 100):");
        double deposito2 =  Double.parseDouble(deposito2Texto);
         c2.depositar(deposito2);
         c1.exibirSaldo();
          c2.exibirSaldo();
         String saqueTexto = JOptionPane.showInputDialog("Digite o valor do saque da Conta Corrente ( 500):");
          double saque = Double.parseDouble(saqueTexto);
         c1.sacar(saque);
          String depositoInvalidoTexto = JOptionPane.showInputDialog(" Testar se aceita valores negativos (-10 ):");
           double depositoInvalido =  Double.parseDouble(depositoInvalidoTexto);
          c1.depositar(depositoInvalido);
          c1.fecharMes();  
         c2.fecharMes();              
          c1.exibirSaldo();  
         c2.exibirSaldo();
           }
          }



