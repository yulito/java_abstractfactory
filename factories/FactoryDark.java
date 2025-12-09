/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import interfacePackage.AbstractFactory;
import interfacePackage.EstiloClaroFactory;
import interfacePackage.EstiloOscuroFactory;
import model.ScreenDarkOne;
import model.ScreenDarkTwo;

/**
 *
 * @author yulia
 */
public class FactoryDark implements AbstractFactory{
   
    @Override
    public EstiloOscuroFactory setConfigDarkStyle(String tipoConfig){
        if(tipoConfig == null){
            return null;
        }else if(tipoConfig.equalsIgnoreCase("dark1")){
            return new ScreenDarkOne(); 
        }else if(tipoConfig.equalsIgnoreCase("dark2")){
            return new ScreenDarkTwo();
        }else{
            return null;
        } 
    }    
    
    @Override
    public EstiloClaroFactory setConfigLightStyle(String tipoConfig){
        //este va en nulo ya que en esta clase no la usamos
        //pero obligatorio implementar esta funcion
        return null; 
    }
}
