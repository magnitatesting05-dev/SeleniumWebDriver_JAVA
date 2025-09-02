package com.qa.robot;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class Test5 {

	public static void main(String[] args) throws Exception {
		//1. Launch the notepad/calculator application
		Runtime.getRuntime().exec("calc.exe");
		Thread.sleep(10000);
		
		//2.Enter the first number
		StringSelection x= new StringSelection("10");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(x, null);
		Thread.sleep(5000);
		
		//press ctrl+v to paste the no in the calculator
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(5000);				
		//3.Click on Add button(+)
		r.keyPress(KeyEvent.VK_ADD);
		r.keyRelease(KeyEvent.VK_ADD);
		Thread.sleep(5000);
		//4.Enter the second number
		StringSelection y= new StringSelection("20");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(y, null);
		Thread.sleep(5000);
		//press ctrl+v to paste the no in the calculator
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(10000);
		
		//5. Click on  Equals button
		r.keyPress(KeyEvent.VK_EQUALS);
		r.keyRelease(KeyEvent.VK_EQUALS);
		Thread.sleep(10000);
		
		//6.right click-----> and copy(ENTER)---> 30 value will be copied  to the clipboard
		r.keyPress(KeyEvent.VK_CONTEXT_MENU);// right click 
		r.keyRelease(KeyEvent.VK_CONTEXT_MENU);
		Thread.sleep(10000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(10000);
		
		//7.get the value from clipboard to eclipse console
		String k=(String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
		System.out.println(k); //30
		Thread.sleep(5000);
		
		int l=Integer.parseInt(k);
		System.out.println(l);
		Thread.sleep(10000);
		
		//8. To close the calculator application by pressing alt+f4
		r.keyPress(KeyEvent.VK_ALT);
		r.keyPress(KeyEvent.VK_F4);
		r.keyRelease(KeyEvent.VK_F4);
		r.keyRelease(KeyEvent.VK_ALT); 
		


	}

}
