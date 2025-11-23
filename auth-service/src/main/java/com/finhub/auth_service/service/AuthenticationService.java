package com.finhub.auth_service.service;

import com.finhub.auth_service.dto.request.AuthenticationRequest;
import com.finhub.auth_service.dto.request.IntrospectRequest;
import com.finhub.auth_service.dto.request.LogoutRequest;
import com.finhub.auth_service.dto.request.RefreshRequest;
import com.finhub.auth_service.dto.response.AuthenticationResponse;
import com.finhub.auth_service.dto.response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthenticationService {
    IntrospectResponse introspect(IntrospectRequest request);
    AuthenticationResponse authenticate(AuthenticationRequest request);
    void logout(LogoutRequest request) throws ParseException, JOSEException;
    AuthenticationResponse refreshToken(RefreshRequest request) throws ParseException, JOSEException;
}
