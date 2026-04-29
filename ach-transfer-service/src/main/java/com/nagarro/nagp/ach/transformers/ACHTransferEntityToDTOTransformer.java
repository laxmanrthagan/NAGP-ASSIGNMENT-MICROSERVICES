package com.nagarro.nagp.ach.transformers;

import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.ach.dto.request.ACHTransferDTO;
import com.nagarro.nagp.ach.entity.ACHTransfer;
/**
 * @author laxmanthagan
 *
 */
@Component
public class ACHTransferEntityToDTOTransformer
		implements Function<ACHTransfer, ACHTransferDTO> {

	@Override
	public ACHTransferDTO apply(ACHTransfer account) {
		return new ACHTransferDTO();
	}

}
