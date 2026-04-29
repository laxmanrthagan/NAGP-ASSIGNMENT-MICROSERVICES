package com.nagarro.nagp.ach.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.nagarro.nagp.ach.entity.ACHTransfer;
/**
 * @author laxmanthagan
 *
 */
@Repository 
public interface ACHTransferRepository extends PagingAndSortingRepository<ACHTransfer, Long> {
	Optional<ACHTransfer> findById(Long id);
	List<ACHTransfer> findAll();
}
