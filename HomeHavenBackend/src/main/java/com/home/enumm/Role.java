package com.home.enumm;

import java.util.Set;

public enum Role 
{
	ADMIN(Set.of(Permission.READ,Permission.DELETE,Permission.WRITE)),
	USER(Set.of(Permission.READ));
	
	Set <Permission> permission;
	
	

	Role (Set < Permission> permission)
	{
		this.permission=permission;
	}
	
	 public Set<Permission> getPermission() 
	 {
			return permission;
	 }

	 public void setPermission(Set<Permission> permission)
	 {
			this.permission = permission;
	 }
}
