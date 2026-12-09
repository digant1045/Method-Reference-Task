package com.task.dec_09;

public class Sparrow extends Bird {
	public Sparrow() {

	}

	public Sparrow(String myVoice) {
		System.out.println("Sparrow constructor voice: "+myVoice);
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
