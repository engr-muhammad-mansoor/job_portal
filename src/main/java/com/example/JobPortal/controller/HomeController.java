package com.example.JobPortal.controller;
import com.example.JobPortal.model.*;
import com.example.JobPortal.service.HomeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping(path = "/home")
public class HomeController {
  @Autowired
  private HomeService HomeService;
  @Autowired
  private ObjectMapper objectMapper;
    @GetMapping(path = "/job")
    public ResponseEntity <JobResponseModel> showAllJobs(@RequestParam(value = "pageNumber",defaultValue = "0",required = false) Integer pageNumber,
                                                       @RequestParam(value = "pageSize",defaultValue ="8",required = false)Integer pageSize) throws RuntimeException {
        return ResponseEntity
                .ok()
                .body(HomeService.showAllJobs(pageNumber,pageSize));
    }
    @PostMapping(path = "job/{jobId}")
    public ResponseEntity<JobModel>showJob(@PathVariable("jobId") long id){
        return ResponseEntity
                .ok()
                .body(HomeService.showJob(id));

    }

    @PostMapping(path = "findjob")
    public ResponseEntity<List<JobModel>> findJobByTitle(@RequestBody FindJobModel findJobModel)throws RuntimeException {
        return ResponseEntity
                .ok()
                .body(HomeService.showAllJobsByTitle(findJobModel));
    }


    @PostMapping(path = "job/{jobId}/apply")
    public ResponseEntity<String> applyForJob(@PathVariable Long jobId,
                                         @RequestParam("file") MultipartFile file,
                                         @RequestParam("userData") String UserData) throws IOException {
        ApplyJobModel applyJobModel=objectMapper.readValue(UserData,ApplyJobModel.class);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(HomeService.applyForJob(jobId,file, applyJobModel));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> viewResume(@PathVariable Long id) {
        String contentType = MediaType.APPLICATION_PDF_VALUE;
        byte[]resumedata=HomeService.viewResume(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .contentType(MediaType.valueOf(contentType))
                .body(resumedata);
    }
}