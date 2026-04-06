package com.adopt.radius.ippool.service;

import com.adopt.radius.dto.PageableResponse;
import com.adopt.radius.dto.PaginationDTO;
import com.adopt.radius.ippool.domain.IPPoolAllocationDtls;
import com.adopt.radius.ippool.model.IPPoolAllocationDtlsDTO;

import java.util.List;

public interface IPPoolAllocationService {
    IPPoolAllocationDtls findByPoolId(Long poolId, Long mvnoId);
    PageableResponse<IPPoolAllocationDtlsDTO> getListByPageAndSize(PaginationDTO paginationDTO, Long poolId) ;
    List<IPPoolAllocationDtls> findAll(Long mvnoId);

    IPPoolAllocationDtls findByIPAndPoolId(Long poolId, String ipAddress);
}
