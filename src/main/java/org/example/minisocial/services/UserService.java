package org.example.minisocial.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;

import org.example.minisocial.ejbs.*;


@Stateless
public class UserService {

	@PersistenceContext(unitName = "hello")
	private EntityManager em;

	public User register(User user) {
		
//		Query query = em.createNamedQuery("findByEmail");
//		query.setParameter("email", user.getEmail());
//		if (query.getSingleResult() != null) {
//			throw new IllegalArgumentException("This Email is Already Registered");
//		}
		System.out.println("Registering user: " + user.getEmail() + ", " + user.getPassword());

		try {
			em.createNamedQuery("findByEmail", User.class)
					.setParameter("email", user.getEmail())
					.getSingleResult();
			throw new IllegalArgumentException("Email already in use.");
		} catch (NoResultException e) {
			em.persist(user);
			return user;

		}
	}
	public User Login(String email, String password) {
		
		Query query = em.createNamedQuery("findByEmailAndPassword");
		query.setParameter("email", email);
		query.setParameter("password", password);
		User user = (User) query.getSingleResult();
		if (user == null) {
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
	public List<User> getAllUsers(){
		TypedQuery<User> query = em.createQuery("SELECT u FROM User u", User.class);
		return List.copyOf(query.getResultList());
	}
	public List<Post> getPosts(Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			throw new IllegalArgumentException("Invalid User!");
		}
		return List.copyOf(user.getPosts());
	}


	public List<PostDto1> getPostsDto(Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			throw new IllegalArgumentException("Invalid User!");
		}
		List<Post> posts = List.copyOf(user.getPosts());

		List<PostDto1> dtos = posts.stream().map(Post::toDto1).collect(Collectors.toList());

		return dtos;
	}

	public List<User> getSuggestions(Long userId) {
		return em.createQuery(
						"SELECT DISTINCT foaf " +
								"FROM User u " +
								"JOIN u.friends f " +
								"JOIN f.friends foaf " +
								"WHERE u.id = :userId " +
								"AND foaf.id <> :userId " +
								"AND foaf NOT MEMBER OF u.friends", User.class)
				.setParameter("userId", userId)
				.getResultList();
	}
}
