package dev.arpit.restaurant.models;

import dev.arpit.restaurant.models.constants.UserType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_user")
public class User extends BaseModel {
  @Column(nullable = false)
  private String name;
  @Column(nullable = false, unique = true)
  private String email;
  private String mobile;
  @Column(nullable = false)
  private String password;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private UserType userType;
  @OneToMany
  @JoinColumn(name = "user_id", referencedColumnName = "id")
  private List<Order> orders;
}