package com.example.securin.NVD.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.example.securin.NVD.Entity.Cve;
import com.example.securin.NVD.Service.CveService;
@RestController
@RequestMapping("/api/cves")
@CrossOrigin
public class CveController {

    @Autowired
    private CveService service;

    @PostMapping("/load")
    public String load(@RequestBody UrlReq body) throws Exception {
        int n = service.fetchFromUrl(body.getUrl());
        return "Saved " + n + " CVEs";
    }

    public static class UrlReq {
        private String url;
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
    }

    @GetMapping
    public Page<Cve> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return service.getAll(page, size);
    }

    @GetMapping("/{id}")
    public Cve detail(@PathVariable String id) {
        return service.getOne(id);
    }
}
