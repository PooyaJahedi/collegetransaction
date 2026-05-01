package org.pooya.commonsvc.security;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Arrays;
import org.apache.commons.codec.binary.Base64;
import org.incn.common.configs.model.ClientPrinciple;
import org.incn.common.configs.model.ProviderDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TokenDecoder {
    private static final Logger log = LoggerFactory.getLogger(TokenDecoder.class);

    public TokenDecoder() {
    }

    public static Object decodeToken(String authorization) {
        String[] split_string = authorization.split("\\.");
        String base64EncodedBody = split_string[1];
        Base64 base64Url = new Base64(true);
        String body = new String(base64Url.decode(base64EncodedBody));
        ObjectMapper mapper = new ObjectMapper();
        JsonNode actualObj = null;

        try {
            actualObj = mapper.readTree(body);
        } catch (JsonProcessingException var18) {
            log.error("can't read the parsed token");
            return null;
        }

        JsonNode userIdJsonNode = actualObj.get("userId");
        JsonNode usernameJsonNode = actualObj.get("username");
        JsonNode rolesJsonNode = actualObj.get("roles");
        JsonNode iinJsonNode = actualObj.get("iin");
        JsonNode providerJsonNode = actualObj.get("provider");
        JsonNode isPlainJsonNode = actualObj.get("isPlain");
        JsonNode channelTypeJsonNode = actualObj.get("channelType");
        ClientPrinciple clientPrinciple = new ClientPrinciple();
        clientPrinciple.setUserId(userIdJsonNode.asLong());
        clientPrinciple.setUsername(usernameJsonNode.asText());
        clientPrinciple.setRoles(Arrays.stream(rolesJsonNode.asText().split(",")).toList());
        clientPrinciple.setIin(iinJsonNode.asText());
        clientPrinciple.setIsPlain(isPlainJsonNode.asBoolean());
        clientPrinciple.setChannelType(channelTypeJsonNode.asLong());
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            ProviderDTO provider = (ProviderDTO)objectMapper.treeToValue(providerJsonNode, ProviderDTO.class);
            clientPrinciple.setProvider(provider);
        } catch (JsonProcessingException e) {
            log.error("can't convert provider to json", e);
        }

        return clientPrinciple;
    }
}
