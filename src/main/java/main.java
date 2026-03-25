/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



import javax.swing.JOptionPane;
public class main {

    public static void main(String[] args) {
        double sb,vp,lp;
        sb = Double.parseDouble(JOptionPane.showInputDialog("Informe o seu salário bruto:"));
        vp = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do empréstimo:"));
        lp = (sb * 0.3);
        if(vp<=lp){
            JOptionPane.showMessageDialog(null,"Empréstimo concedido!");
        }else{
            if(vp>lp){
                JOptionPane.showMessageDialog(null,"Empréstimo negado");
            }
        }
    
        
    }
}
