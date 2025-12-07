package com.example.securin.NVD.Service;

import java.net.URL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.securin.NVD.Entity.Cve;
import com.example.securin.NVD.Repository.CveRepository;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
@Service
public class CveService {

    @Autowired
    private CveRepository repo;

    private RestTemplate rest = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public int fetchFromUrl(String url) throws Exception {

        // 1️⃣ Call API -> get raw JSON text
        String json = rest.getForObject(url, String.class);

        // 2️⃣ Convert to JSON tree
        JsonNode root = mapper.readTree(json);

        JsonNode list = root.path("vulnerabilities");
        int count = 0;

        for (JsonNode v : list) {

            JsonNode c = v.path("cve");
            Cve obj = new Cve();

            // ----- BASIC FIELDS -----
            obj.setId(c.path("id").asText(""));
            obj.setSourceIdentifier(c.path("sourceIdentifier").asText(""));
            obj.setPublished(c.path("published").asText(""));
            obj.setLastModified(c.path("lastModified").asText(""));
            obj.setVulnStatus(c.path("vulnStatus").asText(""));

            // ----- DESCRIPTION -----
            JsonNode descArr = c.path("descriptions");
            if (descArr.isArray() && descArr.size() > 0)
                obj.setDescription(descArr.get(0).path("value").asText(""));
            else
                obj.setDescription("");

            // ----- CVSS V2 METRICS -----
            JsonNode cvssArr = c.path("metrics").path("cvssMetricV2");
            if (cvssArr.isArray() && cvssArr.size() > 0) {

                JsonNode cvss = cvssArr.get(0);
                JsonNode data = cvss.path("cvssData");

                obj.setBaseScore(data.path("baseScore").asDouble(0));
                obj.setAccessVector(data.path("accessVector").asText(""));
                obj.setAccessComplexity(data.path("accessComplexity").asText(""));
                obj.setAuthentication(data.path("authentication").asText(""));
                obj.setConfidentialityImpact(data.path("confidentialityImpact").asText(""));
                obj.setIntegrityImpact(data.path("integrityImpact").asText(""));
                obj.setAvailabilityImpact(data.path("availabilityImpact").asText(""));
                obj.setExploitabilityScore(cvss.path("exploitabilityScore").asDouble(0));
                obj.setImpactScore(cvss.path("impactScore").asDouble(0));

            } 
            // ----- SAVE CONFIGURATION JSON -----
            obj.setCpeTableJson(c.path("configurations").toString());

            repo.save(obj);
            count++;
        }

        return count;
    }

    public Page<Cve> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Cve getOne(String id) {
        return repo.findById(id).orElse(null);
    }
}
	