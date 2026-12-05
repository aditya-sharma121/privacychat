package com.privychat;
import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<AppUser,Long>{boolean existsByUserId(String id);Optional<AppUser> findByUserId(String id);}
