package org.bradai.projects.dailyservicesapi.controller;

import org.bradai.projects.dailyservicesapi.entity.SalatTimings;
import org.bradai.projects.dailyservicesapi.service.SalatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/salat")
public class SalatController {
    final private SalatService salatService;
    public SalatController(SalatService salatService){
        this.salatService = salatService;
    }
    @GetMapping("/times")
    ResponseEntity<SalatTimings> getSalateTimes(final String city){



    }
}
