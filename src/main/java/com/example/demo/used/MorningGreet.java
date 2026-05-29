package com.example.demo.used;

/**
 * 朝の挨拶を行う
 */
//@Component	コメントアウトします
public class MorningGreet implements Greet {
	@Override
	public String greeting() {
		return "おはようございます";
	}
}
