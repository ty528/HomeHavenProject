package com.home.exceptionhandling;

public class UserAlreadyExisted extends RuntimeException
{
	public UserAlreadyExisted(String message)
	{
		super(message);
	}
}
