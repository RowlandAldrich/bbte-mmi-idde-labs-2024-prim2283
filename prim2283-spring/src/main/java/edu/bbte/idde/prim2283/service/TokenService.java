package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataaccess.TokenRepository;


public class TokenService {

    private final TokenRepository tokenRepository;

    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    public void loadData()
    {
        //tokenRepository.loadData();
    }
}