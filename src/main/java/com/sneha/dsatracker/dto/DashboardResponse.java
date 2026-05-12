package com.sneha.dsatracker.dto;

public class DashboardResponse {

    private long totalQuestions;

    private long solvedQuestions;

    private long unsolvedQuestions;

    private long easyQuestions;

    private long mediumQuestions;

    private long hardQuestions;

    private double progress;

    public DashboardResponse() {
    }

    public DashboardResponse(
            long totalQuestions,
            long solvedQuestions,
            long unsolvedQuestions,
            long easyQuestions,
            long mediumQuestions,
            long hardQuestions,
            double progress
    ) {

        this.totalQuestions = totalQuestions;
        this.solvedQuestions = solvedQuestions;
        this.unsolvedQuestions = unsolvedQuestions;
        this.easyQuestions = easyQuestions;
        this.mediumQuestions = mediumQuestions;
        this.hardQuestions = hardQuestions;
        this.progress = progress;
    }

    public long getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(long totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public long getSolvedQuestions() {
        return solvedQuestions;
    }

    public void setSolvedQuestions(long solvedQuestions) {
        this.solvedQuestions = solvedQuestions;
    }

    public long getUnsolvedQuestions() {
        return unsolvedQuestions;
    }

    public void setUnsolvedQuestions(long unsolvedQuestions) {
        this.unsolvedQuestions = unsolvedQuestions;
    }

    public long getEasyQuestions() {
        return easyQuestions;
    }

    public void setEasyQuestions(long easyQuestions) {
        this.easyQuestions = easyQuestions;
    }

    public long getMediumQuestions() {
        return mediumQuestions;
    }

    public void setMediumQuestions(long mediumQuestions) {
        this.mediumQuestions = mediumQuestions;
    }

    public long getHardQuestions() {
        return hardQuestions;
    }

    public void setHardQuestions(long hardQuestions) {
        this.hardQuestions = hardQuestions;
    }

    public double getProgress() {
        return progress;
    }

    public void setProgress(double progress) {
        this.progress = progress;
    }
}