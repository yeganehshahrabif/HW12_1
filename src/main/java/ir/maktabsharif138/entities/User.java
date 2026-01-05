package ir.maktabsharif138.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class User extends BaseEntity{

    public static final String USERNAME_COLUMN = "username";
    public static final String PASSWORD_COLUMN = "password";

    @Column(name = USERNAME_COLUMN, unique = true, nullable = false, length = 50)
    private String username;


    @Column(name = PASSWORD_COLUMN, nullable = false, length = 50)
    private String password;




}
