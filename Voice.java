package com.task.dec_09;

public class Voice {
	
	public Voice() {
		System.out.println("Non parameter voice!!!!");
	}
	
	public Voice(String myVoice) {
		System.out.println("Parametererized construtor Voice: "+myVoice);
	}
	
	public void myVoice1(String myVoice) {
		System.out.println("Voice: "+myVoice);
	}
	
	public static void myVoice2(String myVoice) {
		System.out.println("Voice: "+myVoice);
	}
}
