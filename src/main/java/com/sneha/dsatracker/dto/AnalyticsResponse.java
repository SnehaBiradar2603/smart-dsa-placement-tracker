package com.sneha.dsatracker.dto;

public class AnalyticsResponse {

    private long totalQuestions;

    private long solvedQuestions;

    private long unsolvedQuestions;

    private double progressPercentage;

    public AnalyticsResponse() {
    }

    public AnalyticsResponse(long totalQuestions,
                             long solvedQuestions,
                             long unsolvedQuestions,
                             double progressPercentage) {

        this.totalQuestions = totalQuestions;
        this.solvedQuestions = solvedQuestions;
        this.unsolvedQuestions = unsolvedQuestions;
        this.progressPercentage = progressPercentage;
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

    public double getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }
}