package com.boa.training.functional;

import com.boa.training.sample.I2;

public class FromJava8Approach {
public static void main(String[] args) {
	I2 i2=()->{
		System.out.println("method test");
		System.out.println("next line within lambda expression");
	};
	i2.test();

}
}