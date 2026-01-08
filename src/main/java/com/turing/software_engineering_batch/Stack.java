/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.software_engineering_batch;

/**
 *
 * @author ThinYuWai
 */
public class Stack {
    
    static final int MAX_SIZE = 10;
    
    private int size = 0;
    private int[] items;
    int top = -1;
    
    public Stack()
    {
        this.items = new int[MAX_SIZE];
    }
    public void push(int i) {
        this.size++;
        this.items[++this.top] = i;
    }
    
    public int pop() {
        
        this.size--;
        return this.items[this.top--];
    }
    
    public int getSize() {
        return this.size;
    }
    
    public int peek() {
        return this.items[this.top];
    }
}
