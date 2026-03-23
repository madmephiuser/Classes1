/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

/**
 *
 * @author Professional
 */
class DoubleDeerMeat extends ToppingDecorator {
    
    public DoubleDeerMeat(Order order) {
        super(order);
    }
    
    @Override
    public String getDiscription() {
        return super.getDescription() + " + Двойная порция оленины";
    }
    
    @Override
    public double getCost() {
        return super.getCost() + 20.0;
    }

}

