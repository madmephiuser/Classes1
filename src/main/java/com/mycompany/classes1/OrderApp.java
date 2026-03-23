/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classes1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;


public class OrderApp extends JFrame {
    private JCheckBox fireSauceCheck;
    private JCheckBox doubleDeerMeatCheck;
    private JCheckBox snowBerriesCheck;
    private JCheckBox nordBreadCheck;
    private JTextArea outputArea;
    private JButton orderButton;
    private final List<JCheckBox> allToppings;
    private final Map<JCheckBox, Function<Order, Order>> decoratorMap;

    public OrderApp() {
        setTitle("Оформление заказа");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        layoutComponents();
        
        allToppings = List.of(fireSauceCheck, doubleDeerMeatCheck, snowBerriesCheck, nordBreadCheck);
        decoratorMap = createDecoratorMap();
        
        attachEvents();
        pack();
        setVisible(true);
    }
    
    private void initComponents() {
        fireSauceCheck = new JCheckBox("Огненный соус + 10 септимов");
        doubleDeerMeatCheck = new JCheckBox("Двойная порция оленины + 20 септимов");
        snowBerriesCheck = new JCheckBox("Снежные ягоды + 5 септимов");
        nordBreadCheck = new JCheckBox("Нордская лепешка + 7 септимов");
        
        orderButton = new JButton("Оформить заказ");
        outputArea = new JTextArea();
        outputArea.setEditable(false);
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel mainPanel = new JPanel();

        JPanel baseMealPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        baseMealPanel.add(new JLabel("Основное блюдо:"));
        baseMealPanel.add(new JLabel("Нордское рагу - 50 септимов"));
        baseMealPanel.setBorder(BorderFactory.createTitledBorder("Основное блюдо"));
        
        JPanel toppingsPanel = new JPanel();
        toppingsPanel.setLayout(new BoxLayout(toppingsPanel, BoxLayout.Y_AXIS));
        toppingsPanel.setBorder(BorderFactory.createTitledBorder("Добавки :"));  
        toppingsPanel.add(fireSauceCheck);
        toppingsPanel.add(doubleDeerMeatCheck);
        toppingsPanel.add(snowBerriesCheck);
        toppingsPanel.add(nordBreadCheck);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(orderButton);

        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Ваш заказ"));
        outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        mainPanel.add(baseMealPanel, BorderLayout.NORTH);
        mainPanel.add(toppingsPanel, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.NORTH);
        add(outputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private Map<JCheckBox, Function<Order, Order>> createDecoratorMap() {
        Map<JCheckBox, Function<Order, Order>> map = new HashMap<>();
        map.put(fireSauceCheck, FireSauce::new);
        map.put(doubleDeerMeatCheck, DoubleDeerMeat::new);
        map.put(snowBerriesCheck, SnowBerries::new);
        map.put(nordBreadCheck, NordBread::new);
        return map;
    }
    
    private void attachEvents() {
        for (JCheckBox checkBox : allToppings) {
            checkBox.addItemListener(e -> {
                long selectedCount = allToppings.stream()
                    .filter(JCheckBox::isSelected)
                    .count();
                    
                if (selectedCount > 3) {
                    checkBox.setSelected(false);
                    JOptionPane.showMessageDialog(this, "Нельзя выбрать более 3 добавок", "Предупреждение", JOptionPane.WARNING_MESSAGE);
                }
            });
        }
        orderButton.addActionListener(this::processOrder);
    }
    
    private int getSelectedCount() {
        return (int) allToppings.stream()
            .filter(JCheckBox::isSelected)
            .count();
    }
    
    private void processOrder(ActionEvent e) {

        Order order = new Stew();

        order = allToppings.stream().filter(JCheckBox::isSelected).reduce(order, (currentOrder, checkBox) -> decoratorMap.get(checkBox).apply(currentOrder), (a, b) -> b);

        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        String currentTime = timeFormat.format(new Date());

        StringBuilder output = new StringBuilder();

        output.append("Время заказа: ").append(currentTime).append("\n\n");
        output.append("Состав заказа:\n");
        output.append(order.getDiscription()).append("\n\n");
        output.append("Итого: ").append(order.getCost()).append(" септимов\n");

        
        outputArea.setText(output.toString());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrderApp());
    }
}