package com.ciferz.mox.model;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Set;

@Data
@Entity
@Table(name="user_data", indexes = {
    @Index(name = "idx_user_name", columnList = "user_name"),
    @Index(name = "idx_email", columnList = "email")
})
public class UserData {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_name", unique = true)
    private String user_name;
    
    private String full_name;
    
    @Column(unique = true)
    private String email;
    
    private String mobile;
    private String secret;
    
    @CreationTimestamp
    private Timestamp cr_date;
    
    private Integer is_active;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_data_roles",
        joinColumns = @JoinColumn(name = "user_data_id"),
        inverseJoinColumns = @JoinColumn(name = "user_role_id")
    )
    private Set<UserRole> roles;

    public UserData() {
    }

    public UserData(Long id, String user_name, String full_name, String email, String mobile, String secret, Timestamp cr_date, Integer is_active) {
        this.id = id;
        this.user_name = user_name;
        this.full_name = full_name;
        this.email = email;
        this.mobile = mobile;
        this.secret = secret;
        this.cr_date = cr_date;
        this.is_active = is_active;
    }
}
