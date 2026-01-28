package com.example.greenTrack.dao.entity;

import com.example.greenTrack.utils.Role;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;
import java.util.stream.Collectors;

@Entity
@Table(name = "users")
@Data
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name ="user_id")
    private UUID id;

    @Column
    private String name;

    @Column(unique = true)
    private String username;

    @Column( unique = true)
    private String email;

    @Column
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Set<Role> roles;

    @Column
    private Boolean isActive;


    @OneToMany(mappedBy = "user")
    private List<CreditEntity> credits;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
         if (this.roles == null || this.roles.isEmpty()) {
            return Collections.emptyList();
        }
        List<SimpleGrantedAuthority> list = new ArrayList<>();
        for (Role role : this.roles) {
            SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("ROLE_" + role.name());
            list.add(simpleGrantedAuthority);
        }
        return list;
    }

   @Override
    public boolean isAccountNonExpired() {
        return true;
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
        return this.isActive;
    }
}
