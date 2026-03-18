package com.deisfansha.si_amto.model;

import com.deisfansha.si_amto.model.amto.SubjectAmto;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tb_role_users")
@Data
public class RoleUsers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    private Boolean active;
}
