package org.example.minisocial;

import jakarta.ejb.EJB;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.minisocial.ejbs.LoginCredentials;

import org.example.minisocial.ejbs.User;
import org.example.minisocial.ejbs.UserDto;
import org.example.minisocial.services.UserService;

import java.util.ArrayList;
import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
//@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {
    @EJB
    UserService userService;

    @GET
    public List<UserDto> test(){
        List<User> users = userService.getAllUsers();
        List<UserDto> userDtos = new ArrayList<>();
        for(User user : users){
            UserDto userDto = new UserDto(user.getName(), user.getBio(), user.getEmail(),
                    user.getPassword(), user.getRole());
            userDtos.add(userDto);
        }
        return userDtos;
    }

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response registerUser(
          User user)
    {
        try {
            User createdUser = userService.register(user);
            return Response.status(Response.Status.CREATED).entity(createdUser).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.CONFLICT).entity(e.getMessage()).build();
        }

    }

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    public UserDto login(LoginCredentials credentials) {
        User user = userService.Login(credentials.getEmail(), credentials.getPassword());
        return new UserDto(user.getName(), user.getBio(), user.getEmail(), user.getPassword(), user.getRole());
    }

    @POST
    @Path("/update/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public UserDto updateUser( User unewUser, @PathParam("id") long id) {
        User user = userService.updateUser(id, unewUser);
        return new UserDto(user.getName(), user.getBio(), user.getEmail(), user.getPassword(), user.getRole());
    }

    @GET
    @Path("/suggest/{id}")
    public List<UserDto> suggestUser(@PathParam("id") long id) {
        List<User> users = userService.getSuggestions(id);
        List<UserDto> userDtos = new ArrayList<>();
        for(User user : users){
            UserDto userDto = new UserDto(user.getName(), user.getBio(), user.getEmail(),
                    user.getPassword(), user.getRole());
            userDtos.add(userDto);
        }
        return userDtos;
    }
}
