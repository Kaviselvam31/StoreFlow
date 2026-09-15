package com.storeflow.dto;

public class EmployeeAttendanceSummaryResponse {

    private long totalEmployees;
    private long presentToday;
    private long absentToday;
    private long onLeaveToday;

    public EmployeeAttendanceSummaryResponse() {
    }

    public EmployeeAttendanceSummaryResponse(
            long totalEmployees,
            long presentToday,
            long absentToday,
            long onLeaveToday) {

        this.totalEmployees = totalEmployees;
        this.presentToday = presentToday;
        this.absentToday = absentToday;
        this.onLeaveToday = onLeaveToday;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public long getPresentToday() {
        return presentToday;
    }

    public void setPresentToday(long presentToday) {
        this.presentToday = presentToday;
    }

    public long getAbsentToday() {
        return absentToday;
    }

    public void setAbsentToday(long absentToday) {
        this.absentToday = absentToday;
    }

    public long getOnLeaveToday() {
        return onLeaveToday;
    }

    public void setOnLeaveToday(long onLeaveToday) {
        this.onLeaveToday = onLeaveToday;
    }
}