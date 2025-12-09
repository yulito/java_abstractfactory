/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import interfacePackage.AbstractFactory;
import interfacePackage.EstiloClaroFactory;
import interfacePackage.EstiloOscuroFactory;
import model.ScreenLightOne;
import model.ScreenLightTwo;



/**
 *
 * @author yulia
 */
public class FactoryLight implements AbstractFactory{    
    
    @Override
    public EstiloClaroFactory setConfigLightStyle(String tipoConfig){
        if(tipoConfig == null){
            return null;
        }else if(tipoConfig.equalsIgnoreCase("light1")){
            return new ScreenLightOne(); 
        }else if(tipoConfig.equalsIgnoreCase("light2")){
            return new ScreenLightTwo();
        }else{
            return null;
        }            
    }    
    
    @Override
    public EstiloOscuroFactory setConfigDarkStyle(String tipoConfig){
        //este va en nulo ya que en esta clase no la usamos
        //pero obligatorio implementar esta funcion
        return null; 
    }
}
