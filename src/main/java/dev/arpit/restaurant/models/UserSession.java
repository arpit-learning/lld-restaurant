package dev.arpit.restaurant.models;

import dev.arpit.restaurant.models.constants.UserSessionStatus;
import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UserSession extends BaseModel {
    private User user;
    private UserSessionStatus sessionStatus;

    public boolean isActive() {
        return this.sessionStatus == UserSessionStatus.ACTIVE;
    }
}