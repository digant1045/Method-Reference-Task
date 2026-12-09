package com.task.dec_09;

public class Parrot extends Bird{
	public Parrot() {
		
	}
	
	public Parrot(String myVoice) {
		System.out.println("Parrot constructor voice: "+myVoice);
	}
	
	@Override
	public void printSound1(String myVoice) {
		sound1.printSound(myVoice);
	}
	
	@Override
	public void printSound2(String myVoice) {
		sound2.printSound(myVoice);
	}
}
