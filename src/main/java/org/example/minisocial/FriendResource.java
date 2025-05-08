package org.example.minisocial;


import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.minisocial.ejbs.FriendRequest;
import org.example.minisocial.ejbs.FriendRequestDto;
import org.example.minisocial.ejbs.User;
import org.example.minisocial.ejbs.UserDto;
import org.example.minisocial.services.FriendRequestService;
import org.example.minisocial.services.UserService;

import java.util.ArrayList;
import java.util.List;

@Path("/friends")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FriendResource {

    @EJB
    FriendRequestService friendRequestService;
    @EJB
    UserService userService;
    @GET
    @Path("/{id}")
    public List<UserDto> viewConnections(@PathParam("id") long id) {
        List<User> friends = userService.getFriends(id);
        List<UserDto> userDtos = new ArrayList<>();
        for(User friend : friends){
            userDtos.add(friend.toUserDto());
        }
        return userDtos;
    }

    @POST
    @Path("/request/{senderId}/{recieverId}")
    public FriendRequestDto requestFriend(@PathParam("senderId") long senderId,
                                          @PathParam("recieverId") long recieveriD ) {
        FriendRequest friendRequest = friendRequestService.sendRequest(senderId, recieveriD);
        return new FriendRequestDto(friendRequest.getStatus(),friendRequest.getSender().toUserDto(),
                friendRequest.getReceiver().toUserDto(),friendRequest.getId());
    }

    @GET
    @Path("/requests/{id}")
    public List<FriendRequestDto> getFriendRequests(@PathParam("id") long receiverId) {
        List<FriendRequest> requests = friendRequestService.getPendingRequests(receiverId);
        List<FriendRequestDto> friendRequestDtos = new ArrayList<>();
        for(FriendRequest friendRequest : requests){
            friendRequestDtos.add(new FriendRequestDto(friendRequest.getStatus(),
                    friendRequest.getSender().toUserDto(),friendRequest.getReceiver().toUserDto(),
                    friendRequest.getId()));
        }
        return friendRequestDtos;
    }

    @POST
    @Path("/respond/{id}")
    public FriendRequestDto respondToRequest(@PathParam("id") long requestId, boolean response) {
        FriendRequest request = friendRequestService.respondToRequest(requestId, response);
        return new FriendRequestDto(request.getStatus(),request.getSender().toUserDto(),
                request.getReceiver().toUserDto(),request.getId());
    }
}
