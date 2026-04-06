package com.adopt.radius.services;

import java.util.List;
import java.util.Optional;

import com.adopt.radius.entity.RoleScreens;
import com.adopt.radius.entity.Staff;

public interface StaffService {

    void saveRoleAndStaff(String queueStaffSuccess, Staff staff, List<RoleScreens> roleScreenList, boolean update,
	    boolean delete,String oldName);

    Optional<Staff> findByUserName(String userName, Long mvnoId);
}
