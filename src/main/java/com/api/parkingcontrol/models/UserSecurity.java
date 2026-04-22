package com.api.parkingcontrol.models;


import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "tb_user")
public class UserSecurity implements  UserDetails , Serializable {
    private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private UUID userId;
 
    @Column(nullable = false, unique = true)
    private String username;
    
    @Column(nullable = false)
    private String password;



    @ManyToMany
    @JoinTable(name = "TB_USERS_ROLES",
                joinColumns = @javax.persistence.JoinColumn(name = "user_id"),
                inverseJoinColumns = @javax.persistence.JoinColumn(name = "role_id"))
    private List<userSecurityRole> roles;
    


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles;
    }

    @Override
    public String getPassword() {
       return this.password;
        
    }

    @Override
    public String getUsername() {
        return this.username;
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean isAccountNonLocked() {
       return true;
      
    }

    @Override
    public boolean isCredentialsNonExpired() {
       return true;
       
    }

    @Override
    public boolean isEnabled() {
        // TODO Auto-generated method stub
        return true;
    }


    
    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserSecurity orElseThrow(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElseThrow'");
    }

    


}
