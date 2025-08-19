package org.example.apim.extensions;

import org.wso2.carbon.apimgt.common.gateway.dto.ExtensionType;
import org.wso2.carbon.apimgt.common.gateway.dto.RequestContextDTO;
import org.wso2.carbon.apimgt.common.gateway.dto.ResponseContextDTO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.checkerframework.checker.units.qual.h;
import org.wso2.carbon.apimgt.common.gateway.dto.ExtensionResponseDTO;
import org.wso2.carbon.apimgt.common.gateway.extensionlistener.ExtensionListener;
import org.wso2.carbon.apimgt.common.gateway.dto.ExtensionResponseStatus;

/**
 * Custom Extension Listener for WSO2 API Manager
 * Returns error responses for demonstration purposes
 */

public class CustomErrorExtensionListener implements ExtensionListener {

    @Override
    public ExtensionResponseDTO preProcessRequest(RequestContextDTO requestContextDTO) {
        // In this example, we don't intercept requests
        ExtensionResponseDTO responseDTO = new ExtensionResponseDTO();
        responseDTO.setResponseStatus(ExtensionResponseStatus.CONTINUE.toString());
        return responseDTO;
    }

    @Override
    public ExtensionResponseDTO postProcessRequest(RequestContextDTO requestContextDTO) {
        // In this example, we don't intercept requests
        ExtensionResponseDTO responseDTO = new ExtensionResponseDTO();
        responseDTO.setResponseStatus(ExtensionResponseStatus.CONTINUE.toString());
        return responseDTO;
    }

    @Override
    public ExtensionResponseDTO preProcessResponse(ResponseContextDTO responseContextDTO) {
        ExtensionResponseDTO responseDTO = new ExtensionResponseDTO();
        responseDTO.setResponseStatus(ExtensionResponseStatus.RETURN_ERROR.toString());
        String errorJson = "{\"error\": \"Internal Server Error\", \"message\": \"An unexpected error occurred\"}";
        byte[] errorBytes = errorJson.getBytes(StandardCharsets.UTF_8);
        
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Content-Length", String.valueOf(errorBytes.length));
        headers.put("abc", "xxxacsdfgh");

        responseDTO.setHeaders(headers);
        responseDTO.setPayload(new ByteArrayInputStream(errorBytes));
        responseDTO.setStatusCode(400);
    
        //responseDTO.setResponseStatus(ExtensionResponseStatus.RETURN_ERROR.toString());
        return responseDTO;
    }

    @Override
    public ExtensionResponseDTO postProcessResponse(ResponseContextDTO responseContextDTO) {
        ExtensionResponseDTO responseDTO = new ExtensionResponseDTO();
        responseDTO.setResponseStatus(ExtensionResponseStatus.RETURN_ERROR.toString());
        return responseDTO;
    }

    @Override
    public String getType() {
        return null;
    }

}
