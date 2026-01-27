package az.orient.statuscheckservice.repository;

import az.orient.statuscheckservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DataUserRepo extends JpaRepository<User, Long> {

    List<User> findUserByStatusAndActive(int status, Integer active);

    User findUserByToken(String context);
}
