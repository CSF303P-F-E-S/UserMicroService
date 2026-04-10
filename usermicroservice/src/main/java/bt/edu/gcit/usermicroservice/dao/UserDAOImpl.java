package bt.edu.gcit.usermicroservice.dao;

import bt.edu.gcit.usermicroservice.entity.User;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext; // Use this instead of Autowired/Constructor
import jakarta.persistence.TypedQuery;
import java.util.List;
import bt.edu.gcit.usermicroservice.exception.UserNotFoundException;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class UserDAOImpl implements UserDAO {

    // 1. Change to @PersistenceContext and remove 'final' if you had it
    @PersistenceContext
    private EntityManager entityManager;

    // 2. Remove the constructor entirely
    public UserDAOImpl() {
    }

    @Override
    @Transactional // Ensure you have Transactional for write operations
    public User save(User user) {
        return entityManager.merge(user);
    }

    @Override
    public User findByEmail(String email) {
        TypedQuery<User> query = entityManager.createQuery("from User where email =:email", User.class);
        query.setParameter("email", email);
        List<User> users = query.getResultList();
        
        if (users.isEmpty()) {
            return null;
        } else {
            return users.get(0);
        }
    }

    @Override
    public User findByID(int theId) {
        return entityManager.find(User.class, theId);
    }

    @Override
    @Transactional
    public void deleteById(int theId) {
        User user = findByID(theId);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    @Override
    @Transactional
    public void updateUserEnabledStatus(int id, boolean enabled) {
        User user = entityManager.find(User.class, id);
        if (user == null) {
            throw new UserNotFoundException("User not found with id " + id);
        }
        user.setEnabled(enabled);
        // Note: With merge/persist in a transaction, the change is tracked automatically
        entityManager.merge(user); 
    }
}