/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfacePackage.EstiloClaroFactory;

/**
 *
 * @author yulia
 */
public class ScreenLightOne implements EstiloClaroFactory{
    
    @Override
    public void getConfigLightStyle(){
    
        System.out.println("Aquí se construiría una ventana con componentes CLAROS configuracion 1");
    }
    
}
