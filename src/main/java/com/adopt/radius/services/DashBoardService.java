package com.adopt.radius.services;

import com.adopt.radius.entity.LiveUser;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

public interface DashBoardService {
    Map<String,Integer> getDailyConsumeDataOfLastSevenDays(Integer mvnoId) throws ParseException;
    Long connectedUser(Integer mvnoId);
    Map<String,Integer> getAvgSessionTimeByDate(Integer mvnoId) throws ParseException;
    Map<String,Integer> getAuthFailureData(Integer mvnoId) throws ParseException;
    Map<String,Integer> getDailyConsumeDataOfLastSevenDaysForPWSC(Integer mvnoId,Long locationId) throws ParseException;
    Long connectedUserForPWSC(Integer mvnoId,Long locationId);
    Map<String,Integer> getAvgSessionTimeByDateForPWSC(Integer mvnoId,Long locationId) throws ParseException;
    Map<String,Integer> getAuthFailureDataForPWSC(Integer mvnoId,Long locationId) throws ParseException;


}
