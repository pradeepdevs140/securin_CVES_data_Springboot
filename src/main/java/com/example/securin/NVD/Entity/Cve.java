package com.example.securin.NVD.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cve {

    public Cve(String id, String sourceIdentifier, String published, String lastModified, String vulnStatus,
			String description, Double baseScore, Double exploitabilityScore, Double impactScore, String accessVector,
			String accessComplexity, String authentication, String confidentialityImpact, String integrityImpact,
			String availabilityImpact, String cpeTableJson) {
		super();
		this.id = id;
		this.sourceIdentifier = sourceIdentifier;
		this.published = published;
		this.lastModified = lastModified;
		this.vulnStatus = vulnStatus;
		this.description = description;
		this.baseScore = baseScore;
		this.exploitabilityScore = exploitabilityScore;
		this.impactScore = impactScore;
		this.accessVector = accessVector;
		this.accessComplexity = accessComplexity;
		this.authentication = authentication;
		this.confidentialityImpact = confidentialityImpact;
		this.integrityImpact = integrityImpact;
		this.availabilityImpact = availabilityImpact;
		this.cpeTableJson = cpeTableJson;
	}
    public Cve() {
    	
    }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSourceIdentifier() {
		return sourceIdentifier;
	}

	public void setSourceIdentifier(String sourceIdentifier) {
		this.sourceIdentifier = sourceIdentifier;
	}

	public String getPublished() {
		return published;
	}

	public void setPublished(String published) {
		this.published = published;
	}

	public String getLastModified() {
		return lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public String getVulnStatus() {
		return vulnStatus;
	}

	public void setVulnStatus(String vulnStatus) {
		this.vulnStatus = vulnStatus;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getBaseScore() {
		return baseScore;
	}

	public void setBaseScore(Double baseScore) {
		this.baseScore = baseScore;
	}

	public Double getExploitabilityScore() {
		return exploitabilityScore;
	}

	public void setExploitabilityScore(Double exploitabilityScore) {
		this.exploitabilityScore = exploitabilityScore;
	}

	public Double getImpactScore() {
		return impactScore;
	}

	public void setImpactScore(Double impactScore) {
		this.impactScore = impactScore;
	}

	public String getAccessVector() {
		return accessVector;
	}

	public void setAccessVector(String accessVector) {
		this.accessVector = accessVector;
	}

	public String getAccessComplexity() {
		return accessComplexity;
	}

	public void setAccessComplexity(String accessComplexity) {
		this.accessComplexity = accessComplexity;
	}

	public String getAuthentication() {
		return authentication;
	}

	public void setAuthentication(String authentication) {
		this.authentication = authentication;
	}

	public String getConfidentialityImpact() {
		return confidentialityImpact;
	}

	public void setConfidentialityImpact(String confidentialityImpact) {
		this.confidentialityImpact = confidentialityImpact;
	}

	public String getIntegrityImpact() {
		return integrityImpact;
	}

	public void setIntegrityImpact(String integrityImpact) {
		this.integrityImpact = integrityImpact;
	}

	public String getAvailabilityImpact() {
		return availabilityImpact;
	}

	public void setAvailabilityImpact(String availabilityImpact) {
		this.availabilityImpact = availabilityImpact;
	}

	public String getCpeTableJson() {
		return cpeTableJson;
	}

	public void setCpeTableJson(String cpeTableJson) {
		this.cpeTableJson = cpeTableJson;
	}

	@Id
    private String id;

    private String sourceIdentifier;
    private String published;
    private String lastModified;
    private String vulnStatus;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double baseScore;
    private Double exploitabilityScore;
    private Double impactScore;

    @Column(columnDefinition = "TEXT")
    private String accessVector;
    @Column(columnDefinition = "TEXT")
    private String accessComplexity;
    @Column(columnDefinition = "TEXT")
    private String authentication;
    @Column(columnDefinition = "TEXT")
    private String confidentialityImpact;
    @Column(columnDefinition = "TEXT")
    private String integrityImpact;
    @Column(columnDefinition = "TEXT")
    private String availabilityImpact;

    @Column(columnDefinition = "LONGTEXT")
    private String cpeTableJson;   // store cpe list as JSON
}
