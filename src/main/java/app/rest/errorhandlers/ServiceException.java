package app.rest.errorhandlers;

import java.io.PrintWriter;
import java.io.StringWriter;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.NotFoundException;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;


//b DEFAULT EXCEPTION HANDLER 

@Provider
public class ServiceException extends Exception implements
                ExceptionMapper<Throwable> 
{
    private static final long serialVersionUID = 1L;
 
    public ServiceException() {
        super("Something bad has happened");
    }
 
    public ServiceException(String string) {
        super(string);
    }

    // helper so controllers can return a 404
    public static WebApplicationException notFound(String message) {
        return new NotFoundException(Response.status(Response.Status.NOT_FOUND)
                .entity(message).type(MediaType.TEXT_PLAIN).build());
    }
 
    // helper so controllers can return a 400 for invalid input
    public static WebApplicationException badRequest(String message) {
        return new BadRequestException(Response.status(Response.Status.BAD_REQUEST)
                .entity(message).type(MediaType.TEXT_PLAIN).build());
    }
 
    @Override
    public Response toResponse(Throwable exception) 
    {
    	if (exception instanceof WebApplicationException) {
    		return ((WebApplicationException) exception).getResponse();
    	}
    	
    	// anything else: throw an error message as a big block of text lmao
    	StringWriter sw = new StringWriter();
        exception.printStackTrace(new PrintWriter(sw));
        String exceptionAsString = sw.toString();
        
        return Response.status(500).entity(exceptionAsString)
                                    .type("text/plain").build();
    }
}
