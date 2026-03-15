package com.phonepe.phonepay_wallet.repository;

import com.phonepe.phonepay_wallet.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUpiId(String upiId);

}