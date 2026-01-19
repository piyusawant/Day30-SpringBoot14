package com.example.springbootfilehandling.dto;

public class FileResponse
{
    private String fileName;
    private String fileType;
    private long size;
    private String filePath;

    public FileResponse(String fileName, String fileType, long size, String filePath)
    {
        this.fileName = fileName;
        this.fileType = fileType;
        this.size = size;
        this.filePath = filePath;
    }

    public String getFileName()
    {
        return fileName;
    }
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    public String getFileType() {
        return fileType;
    }
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
    public long getSize() {
        return size;
    }
    public void setSize(long size) {
        this.size = size;
    }
    public String getFilePath() {
        return filePath;
    }
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
