package com.back2u.model;

public class Claim {
    private int claimId;
    private int reportId;
    private String claimantName;
    private String claimDescription;

    //private String claimStatus;

    //enum use krke
    private ClaimStatus claimStatus;

    //public Claim(int claimId, int reportId, String claimantName, String claimDescription, String claimStatus)
    public Claim(int claimId, int reportId, String claimantName, String claimDescription, ClaimStatus claimStatus)
    {
        this.claimId=claimId;
        this.reportId=reportId;
        this.claimantName=claimantName;
        this.claimDescription=claimDescription;
        this.claimStatus=claimStatus;
    }

    public void setClaimId(int newClaimId)
    {
        claimId=newClaimId;
    }

    public int getClaimId()
    {
        return claimId;
    }

    public void setReportId(int newReportId)
    {
        reportId=newReportId;
    }

    public int getReportId()
    {
        return reportId;
    }

    //public void setClaimantName(String newClaimantName)
    public void setClaimantName(ClaimStatus newClaimantName)
    {
        claimantName=newClaimantName;
    }

    public String getClaimantName()
    {
        return claimantName;
    }

    public void setClaimDescription(String newClaimDescription)
    {
        claimDescription=newClaimDescription;
    }

    public String getClaimDescription()
    {
        return claimDescription;
    }

    //public void setClaimStatus(String newClaimStatus)
    public void setClaimStatus(ClaimStatus newClaimStatus)
    {
        claimStatus=newClaimStatus;
    }

    //public String getClaimStatus()
    public ClaimStatus getClaimStatus()
    {
        return claimStatus;
    }

    public String toString()
    {
        return "Claim ID: " + claimId + "\n" + "Report ID: " + reportId + "\n" + "Claimant Name: " + claimantName + "\n" + "Claim Description: " + claimDescription + "\n" + "Claim Status: " + claimStatus;
    }
}
