package in.venkyit.bind;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class EnquiryDto {

    private Integer enquiry_Id;

    private String studentName;

    private String contactNumber;

    private String classMode;

    private String course;

    private String enquiryStatus;

    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate createdDate;

    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate updatedDate;
}
