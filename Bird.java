package com.task.dec_09;



public class Bird {
	Voice voice = new Voice();
	Sound sound1 = voice::myVoice1;
	
	Sound sound2 = Voice::myVoice2;
	
	Sound sound3 = Voice:: new;
	
	public void printSound1(String myVoice) {
		sound1.printSound(myVoice);
	}
	
	public void printSound2(String myVoice) {
		sound2.printSound(myVoice);
	}
	
	
}
