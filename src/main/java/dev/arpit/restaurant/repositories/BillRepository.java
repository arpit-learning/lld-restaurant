package dev.arpit.restaurant.repositories;

import dev.arpit.restaurant.models.Bill;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepository extends JpaRepository<@NonNull Bill, @NonNull Long> {
}