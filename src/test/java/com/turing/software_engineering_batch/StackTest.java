/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.turing.software_engineering_batch;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author ThinYuWai
 */
public class StackTest {
    
    Stack stack = new Stack();
    @Test
    public void pushBaseCase() {
        int orgSize = stack.getSize();
        stack.push(100);
        stack.push(200);
        assertEquals(orgSize+2, stack.getSize());
        assertEquals(200, stack.peek());
        
    }
    
    @Test
    public void popBaseCase() {
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEquals(30, stack.pop());
        assertEquals(2, stack.getSize());
        assertEquals(20, stack.pop());
        assertEquals(1, stack.getSize());
        assertEquals(10, stack.pop());
        assertEquals(0, stack.getSize());
    }

    public Stack getStack() {
        return stack;
    }
    
}
