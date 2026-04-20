/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

/**
 *
 * @author Professional
 */
class Stew implements Order{
    
    @Override
    public String getDiscription(){
        
        return "Нордское рагу";
        
    }
    
    @Override
    public double getCost() {
        return 50.0;
    }
    
}
