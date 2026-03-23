/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

/**
 *
 * @author Professional
 */
class FireSauce extends ToppingDecorator {
    
    public FireSauce(Order order) {
        super(order);
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + Огненный соус";
    }
    
    @Override
    public double getCost() {
        return super.getCost() + 10.0;
    }
}
