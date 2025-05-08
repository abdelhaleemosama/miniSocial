package org.example.minisocial;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.minisocial.ejbs.*;
import org.example.minisocial.services.GroupService;
import org.example.minisocial.services.PostService;
import org.example.minisocial.services.UserService;

import java.util.ArrayList;
import java.util.List;


@Path("/groups")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class GroupResource {

    @EJB
    PostService postService;
    @EJB
    UserService userService;
    @EJB
    GroupService groupService;

    @Path("/{id}")
    @GET
    public List<GroupDto> getUserGroups(@PathParam("id") long id ) {

        return groupService.getUserGroupDtos(id);
    }

    @GET
    public List<GroupDto> getAllGroups() {
        return groupService.getAllGroupDtos();
    }


    @POST
    @Path("/create/{id}")
    public GroupDto createGroup(Group group, @PathParam("id") long id ) {
        return groupService.createGroup(group,id).toDto();
    }

    @Path("/{id}")
    @DELETE
    public void deleteGroup( @PathParam("id") long id ) {
        groupService.deleteGroup(id);
    }

    @POST
    @Path("/join/{groupId}/{userId}")
    public Response joinGroup(@PathParam("groupId") long groupId, @PathParam("userId") long userId ) {
        GroupJoinRequestDto groupJoinRequest = groupService.requestToJoin(userId, groupId);
        if (groupJoinRequest == null) {
            return Response.accepted().build();
        }
        else {
            return Response.accepted().entity(groupJoinRequest).build();
        }
    }

    @POST
    @Path("/leave/{groupId}/{userId}")
    public void leaveGroup(@PathParam("groupId") long groupId, @PathParam("userId") long userId ) {
        groupService.leaveGroup(userId, groupId);
    }

    @GET
    @Path("/pendingRequests/{id}")
    public List<GroupJoinRequestDto> getPendingRequests(@PathParam("id") long id ) {
        return groupService.getPendingRequests(id);
    }

    @POST
    @Path("/respond/{requestId}")
    public GroupJoinRequestDto respondToRequest(@PathParam("requestId") long requestId, Boolean decision ) {
        return groupService.respondToJoinRequest(requestId, decision);
    }

    @POST
    @Path("/post/{userId}/{groupId}")
    public PostDto createPost( Post post, @PathParam("userId") long userId, @PathParam("groupId") long groupId ) {
        return postService.createGroupSpecificPost(post,userId,groupId).toDto();
    }

    @POST
    @Path("/post/remove/{userId}/{postId}")
    public void removePost( @PathParam("userId") long userId, @PathParam("postId") long postId ) {
        groupService.removePostFromGroup(postId,userId);
    }

    @POST
    @Path("/{groupId}/admins/{userId}")
    public Response promoteToAdmin(@PathParam("groupId") Long groupId, @PathParam("userId") Long userId) {
        try {
            groupService.promoteToAdmin(groupId, userId);
            return Response.ok().entity("User promoted to admin.").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @RolesAllowed("ADMIN")
    @DELETE
    @Path("/{groupId}/members/{userId}")
    public Response removeUserFromGroup(@PathParam("groupId") Long groupId, @PathParam("userId") Long userId) {
        try {
            groupService.removeUserFromGroup(groupId, userId);
            return Response.ok().entity("User removed from group.").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }
    @DELETE
    @Path("/{groupId}")
    public Response deleteGroup(@PathParam("groupId") Long groupId) {
        try {
            groupService.deleteGroup(groupId);
            return Response.ok("Group deleted successfully.").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }
}
