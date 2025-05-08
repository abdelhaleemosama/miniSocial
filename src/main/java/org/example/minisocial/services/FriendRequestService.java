package org.example.minisocial.services;


import java.util.ArrayList;
import java.util.List;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import org.example.minisocial.ejbs.FriendRequest;
import org.example.minisocial.ejbs.RequestState;
import org.example.minisocial.ejbs.User;

@Stateless
public class FriendRequestService {

	@PersistenceContext
	private EntityManager em;
	@EJB
	private NotificationService notificationService;
	
	 public FriendRequest sendRequest(Long senderId, Long receiverId) {
		 User sender = em.find(User.class, senderId);
	     User receiver = em.find(User.class, receiverId);
	     if (sender == null || receiver == null) {
	    	 
	         throw new IllegalArgumentException("User not found");
	     }
	     
	     TypedQuery<Long> query = em.createQuery("SELECT COUNT(fr) FROM FriendRequest fr WHERE (fr.sender = :sender AND fr.receiver = :receiver) OR (fr.sender = :receiver AND fr.receiver = :sender)", Long.class);
	     query.setParameter("sender", sender);
	     query.setParameter("receiver", receiver);
         if (query.getSingleResult() > 0) {
            throw new IllegalArgumentException("Friend request already exists or users are friends");
	     }
         
         FriendRequest request = new FriendRequest(sender, receiver);
         em.persist(request);
		 notificationService.notifyFriendRequestReceived(receiverId,senderId);
		 return request;
	 }
	 
	    public FriendRequest respondToRequest(Long requestId, boolean accept) {
	    	FriendRequest request = em.find(FriendRequest.class, requestId);
	    	if (request == null || request.getStatus() != RequestState.Pending) {
	    		throw new IllegalArgumentException("Invalid friend request");
			}
	    	if (accept) {
	    		request.setStatus(RequestState.Accepted);
	    		request.getSender().addFriend(request.getReceiver());
	    		request.getReciever().getRequests().remove(request);
	    		request.getReceiver().addFriend(request.getSender());
				
			}else {
				request.setStatus(RequestState.Rejected);
			}
	    	em.merge(request);
	    	return request;
	    }
	    
	    public List<FriendRequest> getPendingRequests(Long userId) {
			 User user = em.find(User.class, userId);
			 if (user == null) {
				 throw new IllegalArgumentException("Invalid User!");
			 }
			 List<FriendRequest> requests = List.copyOf(user.getRequests());
			 List<FriendRequest> pending = new ArrayList<FriendRequest>();
			 for (FriendRequest request : requests) {
				 if (request.getStatus() == RequestState.Pending) {
					 pending.add(request);
				 }
			 }
			 return pending;
	    }


}
