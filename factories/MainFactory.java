/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import interfacePackage.AbstractFactory;

/**
 *
 * @author yulia
 */
public class MainFactory {
    
    //Esta funcion devuelve un objeto de la clase interface con el tipo de fabrica
    public static AbstractFactory getFactory(String tipoFabrica){
        if(tipoFabrica.equalsIgnoreCase("claro")){
            return new FactoryLight();
        }else if(tipoFabrica.equalsIgnoreCase("oscuro")){
            return new FactoryDark();
        }else{
            return null;
        }
    }
}
