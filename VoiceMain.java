package com.task.dec_09;

public class VoiceMain {
	public static void main(String[] args) {
		Bird s = new Sparrow("Chirp");
		
		s.printSound1("chirp");
		s.printSound2("Chirp");
		
		Bird p = new Parrot();
		
		p.printSound1("Chatter");
		p.printSound2("Chatter");
		
		Parrot p1 = new Parrot("Chatter");
		
		
	}
}
