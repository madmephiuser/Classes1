/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

/**
 *
 * @author Professional
 */
class SnowBerries extends ToppingDecorator {
    
    public SnowBerries(Order order) {
        super(order);
    }
    
    @Override
    public String getDiscription() {
        return super.getDescription() + " + Снежные ягоды";
    }
    
    @Override
    public double getCost() {
        return super.getCost() + 5.0;
    }
    
}
