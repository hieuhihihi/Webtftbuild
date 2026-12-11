package com.example.webtft.service;

import com.example.webtft.wrapper.TeamCompRequest;
import com.example.webtft.wrapper.TeamCompResponse;

import java.util.List;

/**
 * Service quản lý đội hình ĐTCL (TeamComp).
 */
public interface TeamCompService {

    List<TeamCompResponse> getAllComps(String keyword);

    TeamCompResponse getCompById(Long id);

    TeamCompResponse createComp(TeamCompRequest request);

    TeamCompResponse updateComp(Long id, TeamCompRequest request);

    void deleteComp(Long id);

    List<TeamCompResponse> search(String query, Integer lowerLimit, Integer upperLimit, String orderBy, String orderType);

    Integer getCount(String query);
}
