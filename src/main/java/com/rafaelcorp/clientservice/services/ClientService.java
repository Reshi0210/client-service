package com.rafaelcorp.clientservice.services;

import com.rafaelcorp.clientservice.dto.ClientDto;
import com.rafaelcorp.clientservice.exceptions.NotFoundException;
import com.rafaelcorp.clientservice.integrations.dto.AccountDto;

import java.util.List;

public interface ClientService {

    List<ClientDto> getClients();

    ClientDto getClientByEmail(String email) throws NotFoundException;

    List<AccountDto> getAccounts(Long clientId);
}
