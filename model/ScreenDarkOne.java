/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfacePackage.EstiloOscuroFactory;

/**
 *
 * @author yulia
 */
public class ScreenDarkOne implements EstiloOscuroFactory{
    
    @Override
    public void getConfigDarkStyle(){
        System.out.println("Aquí se construiría una ventana con componentes OSCURO configuracion 1");
        
    }
    
}
