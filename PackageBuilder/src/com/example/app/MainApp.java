package com.example.app;


//deployable app which JAR will be created by ANT task
public class MainApp {
	
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Simple App Started as windows service......");
		
		Thread.currentThread().join();
	}
}
