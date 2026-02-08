package com.phegondev.PhegonHotel.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    private String password;
    private String role;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();

    // it translates your database user (with an email and a role) into a format
    // that Spring Security can understand and use for login.

    // It tells Spring Security what this user is allowed to do.
    // For example, if role = "ROLE_ADMIN", this user can do admin things.
    // If role = "ROLE_USER", this user can do user things.
    // Spring Security requires these to be objects of type GrantedAuthority
    // Later, when you secure an endpoint with .hasRole("ADMIN"), Spring checks this
    // specific list to see if the user has that authority.
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role));
        // role will be used to determine the authority of the user.
    }

    // It tells Spring Security what unique identifier the user will type into the
    // login form.
    @Override
    public String getUsername() {
        return email;
    }

    // The next four methods are boolean checks. Spring Security checks these before
    // letting a user log in. If any of them return false, the login is rejected.

    // This account never expires because it returns true. Ideally accounts expairs
    // with 7 days.
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // This account is never locked because it returns true. Ideally accounts should
    // be locked after 5 failed login attempts.
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // The password never expires. Ideally it should expire after 90 days.
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // The user is always active immediately. Ideally accounts should be enabled
    // after email verification.
    @Override
    public boolean isEnabled() {
        return true;
    }

}
