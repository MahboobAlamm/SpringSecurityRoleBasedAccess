package com.example.springsecuritydoblepracice.bean;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrincipal implements UserDetails {

    private Users user;
    public UserPrincipal(Users user) {
        this.user = user;
    }

	public Collection<? extends GrantedAuthority> getAuthorities() {
        return user.getRoles()
                    .stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                    .toList();
    }

	public String getPassword() {
        return user.getPassword();
    }

	public String getUsername(){
        return user.getUsername();
    }


	public boolean isAccountNonExpired() {
		return true;
	}

	public boolean isAccountNonLocked() {
		return true;
	}

	public boolean isCredentialsNonExpired() {
		return true;
	}

	public boolean isEnabled() {
		return true;
	}

}
