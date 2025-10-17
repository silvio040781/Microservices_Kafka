package org.br.mineradora.controller;

import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.br.mineradora.dto.ClientDTO;
import org.br.mineradora.dto.ProposalDetailsDTO;
import org.br.mineradora.service.ProposalService;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/api/proposal/v2")
//@AccessToken
//@Authenticated
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClientController {

    private final Logger LOGGER = LoggerFactory.getLogger(ClientController.class);

    @Inject
    JsonWebToken jsonWebToken;

    @Inject
    ProposalService proposalService;


    @POST
    //@RolesAllowed("proposal-customer")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createProposal(ClientDTO clientDTO) {
        LOGGER.info("--- Recebendo Proposta de Compra ---");

        try {
            LOGGER.info("DUMMY client called....");
            //proposalService.createNewProposal(proposalDetails);
            return Response.ok().build();
        } catch (Exception e) {
            return Response.serverError().build();
        }
    }


}
