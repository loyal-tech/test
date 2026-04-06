package com.adopt.radius.ippool.service;

import com.adopt.radius.dto.PageableResponse;
import com.adopt.radius.dto.PaginationDTO;
import com.adopt.radius.ippool.domain.IPPool;
import com.adopt.radius.ippool.model.IPPoolDTO;

import java.util.*;

public interface IPPoolService {
    boolean duplicateVerifyAtSave(String name, List<Long> mvnoId)throws Exception;
    IPPoolDTO saveIPPool(IPPoolDTO ipPoolDTO, Long mvnoId) throws Exception;
    List<IPPoolDTO> getAllDefaultPool();
    IPPool findByPoolId(Long vlanId, Long mvnoId, boolean isDelete);
    void deleteById(Long i, Long mvnoId) throws Exception;
    PageableResponse<IPPool> getListByPageAndSize(Long mvnoId, PaginationDTO paginationDTO) ;
    List<IPPool> findAll(Long mvnoId);
    List<IPPool> findAvailableIPPools(Long mvnoId);

}
