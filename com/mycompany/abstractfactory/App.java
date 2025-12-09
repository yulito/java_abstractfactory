/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.abstractfactory;

import factories.MainFactory;
import interfacePackage.AbstractFactory;
import interfacePackage.EstiloClaroFactory;

/**
 *
 * @author yulia
 */
public class App {

    public static void main(String[] args) {
        //primero creamos objeto de la clase AbstractFactory
        AbstractFactory absFAC = MainFactory.getFactory("claro");
        //seleccionamos la configuracion
        EstiloClaroFactory iLight1 = absFAC.setConfigLightStyle("light1");
        //mostramos resultado
        iLight1.getConfigLightStyle();
    }
}
