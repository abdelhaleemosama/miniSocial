package Resources;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import App.UserService;
import ejbs.User;

@Stateless
@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

	@EJB
	UserService userService;
	 @POST
	    public Response register(User user) {
	        try {
	            User createdUser = userService.register(user);
	            return Response.status(Response.Status.CREATED).entity(createdUser).build();
	        } catch (IllegalArgumentException e) {
	            return Response.status(Response.Status.CONFLICT).entity(e.getMessage()).build();
	        }
	    }
}
