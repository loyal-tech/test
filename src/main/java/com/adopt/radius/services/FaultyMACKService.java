package com.adopt.radius.services;

import com.adopt.radius.dto.PaginationDTO;
import com.adopt.radius.entity.FaultyMAC;
import com.adopt.radius.entity.LiveUser;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.awt.print.Pageable;
import java.util.List;

public interface FaultyMACKService {
    public FaultyMAC saveMack(FaultyMAC mack);
    public FaultyMAC updateMack(FaultyMAC mack);
    public void deleteMack(String mack,Integer mvnoId);
    public FaultyMAC findByMacId(String mackId);
    public FaultyMAC findById(Long macId);

    Page<FaultyMAC> getAll(Integer mvnoId, PaginationDTO paginationDTO, HttpServletRequest request);

    void uploadXl(MultipartFile file, Integer mvnoId);
}
