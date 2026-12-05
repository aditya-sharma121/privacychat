package com.privychat.user;
import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<AppUser,Long>{boolean existsByUserId(String userId);Optional<AppUser> findByUserId(String userId);}