package com.praveen.BankProject;

import java.util.ArrayList;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;


@Path("Bank")
public class BankAPIs {

	BankOperations operation = new BankOperations();

	@GET
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public ArrayList<BankData> getDetails(){
		return operation.viewAccount();
	}

	@GET
	@Path("{id}")
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public BankData getDetailes(@PathParam("id")int id) {
		return operation.viewAccount(id);
	}

	@POST
	@Path("/create")
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public BankData createAccount(BankData data) {
		return operation.createAccount(data);
	}

	@PUT
	@Path("/update/{id}")
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Response alterData(@PathParam("id")int id, BankData data) {
		BankData existing = operation.viewAccount(id);
		if(existing == null || existing.getId() == 0) {
			return Response.status(Response.Status.NOT_FOUND)
					.entity("Account number " + id + " not found.")
					.type(MediaType.TEXT_PLAIN)
					.build();
		}
		existing = operation.updateAccount(id, data);
		System.out.println(existing);
		return Response.ok("Account updated successfully..").build();
	}

	@DELETE
	@Path("/delete/{id}")
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Response deleteAccount(@PathParam("id")int id) {
		BankData existing = operation.viewAccount(id);
		if(existing == null || existing.getId() == 0) {
			return Response.status(Response.Status.NOT_FOUND)
					.entity("Account number " + id + " not found.")
					.type(MediaType.APPLICATION_JSON)
					.build();
		} else {
			operation.deleteAccount(id);
		return Response.ok("Account deleted successfully..").build();
		}
	}
}
