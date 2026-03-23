/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

/**
 *
 * @author Professional
 */
abstract class ToppingDecorator implements Order {
    
    protected Order decoratedOrder;
    
    public ToppingDecorator(Order order) {
        this.decoratedOrder = order;
    }
    
    public String getDescription() {
        return decoratedOrder.getDiscription();
    }
    
    @Override
    public double getCost() {
        return decoratedOrder.getCost();
    }
}
