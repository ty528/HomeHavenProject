package com.home.exceptionhandling;

public class AddressAlreadyPresent extends RuntimeException 
{
		public AddressAlreadyPresent(String message)
		{
			super(message);
		}

}
