package org.acme;

public class ProcessStatus {
    public String processId;
    public String status;
    public int progress;

    public ProcessStatus() {}

    public ProcessStatus(String processId, String status, int progress) {
        this.processId = processId;
        this.status = status;
        this.progress = progress;
    }
}

