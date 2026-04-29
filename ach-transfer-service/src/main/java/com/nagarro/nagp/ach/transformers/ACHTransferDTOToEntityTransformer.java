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
public class ACHTransferDTOToEntityTransformer implements Function<ACHTransferDTO, ACHTransfer> {

	@Override
	public ACHTransfer apply(ACHTransferDTO achTransferDTO) {
		ACHTransfer achTransfer = new ACHTransfer();
		return achTransfer;
	}

}
