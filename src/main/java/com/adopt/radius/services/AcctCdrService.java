package com.adopt.radius.services;


import com.adopt.radius.dto.CDRSearchDTO;
import com.adopt.radius.helper.AcctCdrSearchDTO;
import com.adopt.radius.helper.AcctShowDTO;
import org.springframework.data.domain.Page;

import com.adopt.radius.dto.PaginationDTO;
import com.adopt.radius.entity.AcctCdr;

import javax.servlet.http.HttpServletRequest;

public interface AcctCdrService {

	Page<AcctCdr> findAllAcctCdr(Integer mvnoId, PaginationDTO paginationDTO, HttpServletRequest request);
	void deleteAcctCdrById(Long id, Integer mvnoId);
	Page<AcctCdr> findAcctCrdUsingFilter(CDRSearchDTO paginationDTO, Integer mvnoId);
	AcctCdr findAcctCdrById(Long cdrId, Integer mvnoId);

   Page<AcctShowDTO> findAcctCdrByRequest(AcctCdrSearchDTO acctCdrSearchDTO , Integer mvnoId);
}
