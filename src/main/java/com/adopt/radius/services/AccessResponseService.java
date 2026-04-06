package com.adopt.radius.services;

import com.adopt.radius.dto.AccessResponseDto;
import com.adopt.radius.entity.AccessResponse;
import com.adopt.radius.utils.PaginationRequestDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AccessResponseService {

    AccessResponse saveAccessResponse(AccessResponseDto accessResponseDto);

    AccessResponse updateAccessResponse(AccessResponseDto accessResponseDto);

    AccessResponse findAccessResponsebyId(Long id);
    Page<AccessResponse> findAccessResponse(PaginationRequestDTO requestDTO);

    AccessResponse deleteAccessResponsebyId(Long id);


}
