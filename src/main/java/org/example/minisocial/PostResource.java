package org.example.minisocial;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.minisocial.ejbs.*;
import org.example.minisocial.services.PostService;
import org.example.minisocial.services.UserService;

import java.util.ArrayList;
import java.util.List;

@Path("/posts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PostResource {

    @EJB
    PostService postService;
    @EJB
    UserService userService;

    @Path("/{id}")
    @GET
    public List<PostDto1> getUserPosts(@PathParam("id") long id ) {
        return userService.getPostsDto(id);
    }

    @POST
    @Path("/create/{id}")
    public PostDto createPost( Post post, @PathParam("id") long id ) {
        return postService.createPost(post,id).toDto();
    }

    @Path("/edit/{id}")
    @POST
    public PostDto1 updatePost( Post post, @PathParam("id") long id ) {
        return postService.updatePost(id,post).toDto1();
    }

    @Path("/{id}")
    @DELETE
    public void deletePost( @PathParam("id") long id ) {
         postService.deletePost(id);
    }

    @Path("/like/{userId}/{postId}")
    @POST
    public LikeDto likePost(@PathParam("userId") long userId, @PathParam("postId") long postId ) {
        return postService.addLike(userId,postId);
    }

    @Path("/comment/{userId}/{postId}")
    @POST
    public CommentDto commentPost( @PathParam("userId") long userId,
                             @PathParam("postId") long postId,
                             String comment ) {
        return postService.addComment(userId,postId, comment);
    }

    @Path("/unComment/{userId}/{postId}")
    @POST
    public void unCommentPost( @PathParam("userId") long commentId,
                                   @PathParam("postId") long postId ) {
        postService.removeComment(postId, commentId );
    }

    @Path("/unLike/{userId}/{postId}")
    @POST
    public void unLikePost( @PathParam("userId") long likeId,
                               @PathParam("postId") long postId ) {
        postService.removeLike(postId, likeId );
    }

    @Path("/feed/{id}")
    @GET
    public List<PostDto1> getFeed(@PathParam("id") long id) {

        List<Post> userPosts = List.copyOf(postService.getFeed(id));
        List<PostDto1> postDtos = new ArrayList<>();
        for (Post post : userPosts) {
            postDtos.add(post.toDto1());
        }
        return postDtos;
    }

}
