package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.ReqResDTO;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.ENUM.RequestStatus;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Requests;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.repo.DoctorRepo;
import com.mediQueue.mediQueue_backend.repo.MedicalCenterRepo;
import com.mediQueue.mediQueue_backend.repo.RequestRepo;
import com.mediQueue.mediQueue_backend.service.DoctorInterface;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class DoctorIMPL implements DoctorInterface {
    @Autowired
    DoctorRepo doctorRepo;
    @Autowired
    MedicalCenterRepo medicalCenterRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    RequestRepo RequestRepo;

    @Override
    public ArrayList<DoctorOwnedMedicalCentersResponse> getReqMedicalCenters(User currentUser) {
        // Implement the logic to retrieve the required medical centers for the doctor
        // For now, returning a placeholder response
        Doctor doc = doctorRepo.findByUser_Id(currentUser.getId()).orElse(null);
        if (doc == null) {
            throw new RuntimeException("Doctor not found for the current user.");
        }
        System.out.println("Doctor found: " + doc.getId());
        List<MedicalCenter> reqMedCenters = doctorRepo.findAvailableMedicalCenters(doc.getId());
        // Add the required medical centers to the list
        ArrayList<DoctorOwnedMedicalCentersResponse> responseList = new ArrayList<>();
        for (MedicalCenter medCenter : reqMedCenters) {
            responseList.add(modelMapper.map(medCenter, DoctorOwnedMedicalCentersResponse.class));
        }
        return responseList;
    }

    @Override
    public String requestMedicalCenter(User currentUser, Long medicalCenterId) {
        Doctor doc = doctorRepo.findByUser_Id(currentUser.getId()).orElse(null);
        MedicalCenter medCenter = medicalCenterRepo.findById(medicalCenterId).orElse(null);
        if (doc == null || medCenter == null) {
            throw new RuntimeException("Doctor or Medical Center not found.");
        }
        Requests request = new Requests();
        request.setDoctor(doc);
        request.setMedicalCenter(medCenter);
        try {
            RequestRepo.save(request);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while saving the request.", e);
        }
        return "Done";
    }

    @Override
    public ArrayList<ReqResDTO> getRequests(User currentUser) {
        Doctor doc = doctorRepo.findByUser_Id(currentUser.getId()).orElse(null);
        if (doc == null) {
            throw new RuntimeException("Doctor not found for the current user.");
        }
        Set<Requests> requests = doc.getRequests();
        ArrayList<ReqResDTO> responseList = new ArrayList<>();
        for (Requests req : requests) {
            ReqResDTO dto = new ReqResDTO();
            dto.setId(req.getId());
            dto.setDoctorName(req.getDoctor().getUser().getName());
            dto.setMedicalCenterName(req.getMedicalCenter().getName());
            dto.setStatus(req.getStatus());
            dto.setContactNumber(req.getDoctor().getPhone_number());
            responseList.add(dto);
        }
        return responseList;
    }

    @Override
    public ArrayList<ReqResDTO> getIncomingRequests(User currentUser) {
        Doctor ownerDoctor = doctorRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found for the current user."));

        List<Requests> requests = RequestRepo.findIncomingRequestsForOwnedMedicalCenters(ownerDoctor.getId());
        ArrayList<ReqResDTO> responseList = new ArrayList<>();
        for (Requests request : requests) {
            ReqResDTO dto = new ReqResDTO();
            dto.setId(request.getId());
            dto.setDoctorName(request.getDoctor().getUser().getName());
            dto.setMedicalCenterName(request.getMedicalCenter().getName());
            dto.setStatus(request.getStatus());
            dto.setContactNumber(request.getDoctor().getPhone_number());
            responseList.add(dto);
        }
        return responseList;
    }

    @Override
    @Transactional
    public String solveRequest(User currentUser, Long requestId, String status) {
        Doctor ownerDoctor = doctorRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new BadRequest("Doctor profile not found for the authenticated user."));
        Requests request = RequestRepo.findById(requestId)
                .orElseThrow(() -> new BadRequest("Request not found."));

        MedicalCenter medicalCenter = request.getMedicalCenter();
        if (medicalCenter.getOwner() == null
                || !medicalCenter.getOwner().getId().equals(ownerDoctor.getId())) {
            throw new BadRequest("Only the medical center owner can solve this request.");
        }

        String normalizedStatus = status == null ? "" : status.trim().toUpperCase(Locale.ROOT);
        if ("ACCEPTED".equals(normalizedStatus)) {
            request.setStatus(RequestStatus.ACCEPTED);

            // The doctor on the request is the doctor being assigned. The
            // authenticated doctor is only the medical center owner.
            Doctor requestingDoctor = request.getDoctor();
            requestingDoctor.getAssignedMedicalCenters().add(medicalCenter);
            medicalCenter.getDoctors().add(requestingDoctor);
            doctorRepo.save(requestingDoctor);
        } else if ("REJECTED".equals(normalizedStatus)) {
            request.setStatus(RequestStatus.REJECTED);
        } else {
            throw new BadRequest("Status must be ACCEPTED or REJECTED.");
        }

        RequestRepo.save(request);
        return "Request status updated successfully.";

    }


}
