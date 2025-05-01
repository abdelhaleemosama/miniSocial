package App;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import ejbs.User;



@Stateless
public class UserService {

	@PersistenceContext(unitName = "hello")
	private EntityManager em;

	public User register(User user) {
		
		Query query = em.createNamedQuery("findByEmail");
		query.setParameter("email", user.getEmail());
		if (query.getSingleResult() != null) {
			throw new IllegalArgumentException("This Email is Already Registered");
		}
		em.persist(user);
		return user;
		
	}
	public User Login(User user) {
		
		Query query = em.createNamedQuery("findByEmailAndPassword");
		query.setParameter("email", user.getEmail());
		query.setParameter("password", user.getPassword());
		if (query.getSingleResult() == null) {
			throw new IllegalArgumentException("This Password is Incorrect");
		}
		
		return user;
		
	}
	
	public User findById(Long id) {
		return em.find(User.class, id);
	}
	
	public User updateUser(Long id, User newUser) {
		User user = em.find(User.class, id);
		if (user == null) {
            throw new IllegalArgumentException("User not found");
        }
		user.setName(newUser.getName());
		user.setBio(newUser.getBio());
		
		Query query = em.createNamedQuery("findByEmail");
		query.setParameter("email", newUser.getEmail());
		User searchResultUser = (User)query.getSingleResult();
		
		if (searchResultUser != null && searchResultUser.getId() != user.getId() ) {
			throw new IllegalArgumentException("This Email is Already Registered");
		}
		
		user.setEmail(newUser.getEmail());
		user.setPassword(newUser.getPassword());
		
		em.merge(user);
		return user;
	}
	
	public List<User> searchUsers(String searchKeyword){
		TypedQuery<User> query = em.createNamedQuery("searchUsers", User.class);
		query.setParameter("searchKeyWoard", searchKeyword);
		return query.getResultList();
	}
	public List<User> getFriends(Long userId) {
        User user = em.find(User.class, userId);
        if (user == null) {
        	throw new IllegalArgumentException("Invalid User!");
        }
        return List.copyOf(user.getFriends());
    }
}
