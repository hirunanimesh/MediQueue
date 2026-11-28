package com.mediQueue.mediQueue_backend.dto.response;

import com.mediQueue.mediQueue_backend.entity.ENUM.RequestStatus;
import lombok.Data;

@Data
public class ReqResDTO {
    private Long id;
    private String doctorName;
    private String medicalCenterName;
    private RequestStatus status;
    private String contactNumber;
}
