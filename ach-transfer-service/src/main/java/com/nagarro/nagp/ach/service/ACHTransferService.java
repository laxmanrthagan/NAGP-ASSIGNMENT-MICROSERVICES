package com.nagarro.nagp.ach.service;

import java.util.List;

import com.nagarro.nagp.ach.dto.request.ACHTransferDTO;
/**
 * @author laxmanthagan
 *
 */
public interface ACHTransferService {
   List<ACHTransferDTO> findAll();
   ACHTransferDTO addAccount(ACHTransferDTO accountDTO);
}
