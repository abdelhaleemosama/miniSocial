package App;


import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import ejbs.FriendRequest;
import ejbs.RequestState;
import ejbs.User;

@Stateless
public class FriendRequestService {
	@PersistenceContext(unitName = "hello")
	private EntityManager em;
	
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
			 return requests;
	    }

}
