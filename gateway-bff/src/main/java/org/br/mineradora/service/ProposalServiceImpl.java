package org.br.mineradora.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.json.bind.JsonbBuilder;
import jakarta.ws.rs.core.Response;
import org.br.mineradora.client.ClientRestClient;
import org.br.mineradora.client.ProposalRestClient;
import org.br.mineradora.dto.ClientDTO;
import org.br.mineradora.dto.ProposalDetailsDTO;
import org.eclipse.microprofile.rest.client.RestClientBuilder;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.net.URI;

@ApplicationScoped
public class ProposalServiceImpl implements ProposalService {

    @Inject
    @RestClient
    ProposalRestClient proposalRestClient;

    @Inject
    @RestClient
    ClientRestClient clientRestClient;

    @Override
    public ProposalDetailsDTO getProposalDetailsById(long proposalId) {
        return proposalRestClient.getProposalDetailsById(proposalId);
    }

    @Override
    public Response createProposal(ProposalDetailsDTO proposalDetails) {
        /*System.out.println(JsonbBuilder.create().toJson(proposalDetails));

        ProposalDetailsDTO dto = ProposalDetailsDTO.builder()
                .proposalId(123L)
                .customer("Acme Corp")
                .priceTonne(new BigDecimal("150.75"))
                .tonnes(100)
                .country("Portugal")
                .proposalValidityDays(30)
                .build();*/

        ObjectMapper mapper = new ObjectMapper();

        try {
            final String json = mapper.writeValueAsString(proposalDetails);

            return proposalRestClient.createProposal(json);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Response removeProposal(long id) {
        return proposalRestClient.removeProposal(id);
    }

    @Override
    public Response createClient(ClientDTO client) {

        System.out.println("Payload enviado: " + client);

        ClientRestClient client2 = RestClientBuilder.newBuilder()
                .baseUri(URI.create("http://localhost:8091/api/proposal/v2"))
                .build(ClientRestClient.class);

        Response response = client2.createClient(new ClientDTO("Silvio"));
        System.out.println("Status: " + response.getStatus());
        System.out.println("Body: " + response.readEntity(String.class));



        return clientRestClient.createClient(client);
    }
}
