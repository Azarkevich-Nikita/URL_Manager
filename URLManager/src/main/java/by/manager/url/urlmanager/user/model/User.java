package by.manager.url.urlmanager.user.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Table(name = "tbl_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"U_PK_id\"")
    private Long id;

    @Column(name = "\"U_login\"")
    private String login;

    @Column(name = "\"U_hash_password\"")
    private String hashPassword;

    @Column(name = "\"U_email\"")
    private String email;

    @Column(name = "\"U_created_at\"")
    private LocalDateTime createdAt = LocalDateTime.now();
}

