package com.adopt.radius.services;

import java.util.List;

import com.adopt.radius.helper.RequestDto;
import org.springframework.data.domain.Page;

import com.adopt.radius.dto.PaginationDTO;
import com.adopt.radius.entity.AuthResponse;

import javax.servlet.http.HttpServletRequest;

public interface AuthResponseService {
	
	Page<AuthResponse> findAllAuthResponse(Integer mvnoId, PaginationDTO paginationDTO, RequestDto requestDto, HttpServletRequest request);
	void deleteAuthResponseById(Long id, Integer mvnoId);
	Page<AuthResponse> findAuthResponseByUserName(PaginationDTO paginationDTO ,String userName, Integer mvnoId);
}
