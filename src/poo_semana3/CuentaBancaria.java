/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo_semana3;

import java.beans.beancontext.BeanContextMembershipEvent;

public class CuentaBancaria {
    private int numeroCuenta;
    private double saldo;

    public CuentaBancaria(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    
    public double getSaldo() {
        return saldo;
    }
    
    public void depositar (double monto){
        if (monto > 0){
            saldo += monto;
            System.out.println("El deposito fue realizado con exito");
        }else{
            System.out.println("El monto debe ser mayor a 0");
        }
    }
    
    public void retirar (double monto){
        if (monto > 0){
            if (monto <= saldo){
                saldo-=monto;
                System.out.println("El retiro fue realizado con exito");

            }else{
                System.out.println("No tiene saldo suficiente");
            }
        }
    }
    
}
