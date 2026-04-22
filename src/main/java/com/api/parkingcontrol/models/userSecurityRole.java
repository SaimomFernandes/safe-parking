package com.api.parkingcontrol.models;

import java.io.Serializable;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.security.core.GrantedAuthority;

import com.api.parkingcontrol.enums.RoleName;

@Entity
@Table(name = "TB_ROLE")
public class userSecurityRole  implements GrantedAuthority, Serializable{
    private static final long serialVersionUID = 1L;

    @Override
    public String getAuthority() {
        return this.roleName.toString();
    }



    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private UUID roleId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleName  roleName; //criando um unum (RoleName) so na aplicaçao




    

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public UUID getRoleId() {
        return roleId;
    }

    public void setRoleId(UUID roleId) {
        this.roleId = roleId;
    }

    public RoleName getRoleName() {
        return roleName;
    }

    public void setRoleName(RoleName roleName) {
        this.roleName = roleName;
    }

    



}
