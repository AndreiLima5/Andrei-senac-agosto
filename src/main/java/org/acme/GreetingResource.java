package org.acme;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import javax.print.attribute.standard.Media;
import java.util.List;

import java.beans.Transient;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Object hello() {
        return new MyEntity( "Hello from Quarkus REST");
    }


    @GET
    @Path("/GetAll")
    @Produces(MediaType.APPLICATION_JSON)
    public List<MyEntity> GetAll(){
        return MyEntity.listAll();
    }

    @POST
    @Transient
    @Consumes(MediaType.APPLICATION_JSON)
    public void insertEntiny (MyEntity entity){
        MyEntity.persist(entity);
    }


    @DELETE
    @Path("{id}")
    @Transactional
    public void delete(@PatcParam("id") int id){
        MyEntity.deleteById()
    }
}
