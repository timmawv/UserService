package avlyakulov.timur.userservice.repository;

import avlyakulov.timur.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("select u from User u left join fetch u.posts order by u.id")
    List<User> findAllWithPosts();

    @Query("select u from User u left join fetch u.groups order by u.id")
    List<User> findAllWithGroups();
}
