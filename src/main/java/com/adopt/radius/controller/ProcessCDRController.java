package com.adopt.radius.controller;


import com.adopt.radius.services.ProcessCDRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
@RestController
@RequestMapping("/AdoptRadius")
public class ProcessCDRController {

    @Autowired
    private ProcessCDRService processCDRService;



    @GetMapping("/download")
    public ResponseEntity<Resource> downloadFile() {
        try {
            byte[] reportBytes = processCDRService.generateProcessCdrReport();
            String filename = "process_cdr_report.xlsx";


              // Convert byte array to Resource using ByteArrayResource
                        Resource reportResource = new ByteArrayResource(reportBytes);

                if (reportResource.exists() || reportResource.isReadable()) {
                    return ResponseEntity.ok()
                            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                            .body(reportResource);
                } else {
                    return ResponseEntity.status(404).body(null);
                }

        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }

}
