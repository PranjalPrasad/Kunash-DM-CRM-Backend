package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.MediaFolderRequest;
import com.DM.CRM.dto.responseDto.MediaFolderResponse;

import java.util.List;

public interface MediaFolderService {

    List<MediaFolderResponse> list(Long clientId);

    MediaFolderResponse create(Long clientId, MediaFolderRequest request);

    MediaFolderResponse rename(Long id, MediaFolderRequest request);

    void delete(Long id);
}