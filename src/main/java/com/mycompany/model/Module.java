
package com.mycompany.model;

public class Module {

    private String moduleId;
    private String moduleCode;
    private String moduleName;
    private String lecturerId;

    public Module(String moduleId, String moduleCode,
            String moduleName, String lecturerId) {

        this.moduleId = moduleId;
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.lecturerId = lecturerId;
    }

    public String getModuleId() {
        return moduleId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getLecturerId() {
        return lecturerId;
    }

    public void setModuleId(String moduleId) {
        this.moduleId = moduleId;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public void setLecturerId(String lecturerId) {
        this.lecturerId = lecturerId;
    }
}
