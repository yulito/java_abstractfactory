/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfacePackage;

/**
 *
 * @author yulia
 */
public interface AbstractFactory {
    EstiloClaroFactory setConfigLightStyle(String tipoConfig);
    EstiloOscuroFactory setConfigDarkStyle(String tipoConfig);
}
