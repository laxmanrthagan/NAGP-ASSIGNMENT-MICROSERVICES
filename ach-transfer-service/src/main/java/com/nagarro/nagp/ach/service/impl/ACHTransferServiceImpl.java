package com.nagarro.nagp.ach.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nagarro.nagp.ach.dto.request.ACHTransferDTO;
import com.nagarro.nagp.ach.repositories.ACHTransferRepository;
import com.nagarro.nagp.ach.service.ACHTransferService;
import com.nagarro.nagp.ach.transformers.ACHTransferDTOToEntityTransformer;
import com.nagarro.nagp.ach.transformers.ACHTransferEntityToDTOTransformer;
/**
 * @author laxmanthagan
 *
 */
@Service
public class ACHTransferServiceImpl implements ACHTransferService {

	@Autowired
	ACHTransferRepository bankAccountRepository;

	@Autowired
	ACHTransferEntityToDTOTransformer accountEntityToDTOTransformer;
	
	@Autowired
	ACHTransferDTOToEntityTransformer accountDTOToEntityTransformer;

	@Override
	public List<ACHTransferDTO> findAll() {
		return this.bankAccountRepository.findAll().stream().map(account -> accountEntityToDTOTransformer.apply(account))
				.collect(Collectors.toList());
	}

	@Override
	public ACHTransferDTO addAccount(ACHTransferDTO accountDTO) {
		return accountEntityToDTOTransformer.apply(bankAccountRepository.save(accountDTOToEntityTransformer.apply(accountDTO)));
	}

}
