package com.mediQueue.mediQueue_backend.service;

import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.ReqResDTO;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;

public interface DoctorInterface {
    public ArrayList<DoctorOwnedMedicalCentersResponse> getReqMedicalCenters(User currentUser);

    String requestMedicalCenter(User currentUser, Long medicalCenterId);

    ArrayList<ReqResDTO> getRequests(User currentUser);

    ArrayList<ReqResDTO> getIncomingRequests(User currentUser);

    String solveRequest(User currentUser, Long requestId, String status);
}
