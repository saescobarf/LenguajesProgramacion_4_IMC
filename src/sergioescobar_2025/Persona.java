/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sergioescobar_2025;

import javax.swing.JOptionPane;

/**
 *
 * @author alexi
 */
public class Persona {
    
    private float peso;
    private float estatura;

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getEstatura() {
        return estatura;
    }

    public void setEstatura(float estatura) {
        this.estatura = estatura;
    }
    
    public float calcularImcPersona(){
        float calculoImc = getPeso()/(getEstatura()*getEstatura());
        
        if(calculoImc < 18.5){
            JOptionPane.showMessageDialog(null, "BAJO PESO");
        }   else if(calculoImc >= 18.5 && calculoImc < 25.0){
                JOptionPane.showMessageDialog(null, "NORMAL");
        }   else if(calculoImc >= 25.0 && calculoImc < 30.0){
                JOptionPane.showMessageDialog(null, "SOBRE PESO");
        }   else if(calculoImc >= 30.0 && calculoImc < 35.0){
                JOptionPane.showMessageDialog(null, "OBESIDAD I");
        }   else if(calculoImc >= 35.0 && calculoImc < 40.0){
                JOptionPane.showMessageDialog(null, "OBESIDAD II");
        }   else {
                JOptionPane.showMessageDialog(null, "OBESIDAD III");
        }
        return Math.round(calculoImc * 100f) / 100f;
    }
}
