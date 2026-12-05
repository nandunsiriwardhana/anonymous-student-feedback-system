
package com.mycompany.service;

import com.mycompany.model.Module;
import com.mycompany.repository.ModuleRepository;

import java.util.Optional;

public class ModuleService {

    private final ModuleRepository moduleRepository;

    public ModuleService() {
        this.moduleRepository = new ModuleRepository();
    }

    public void addModule(Module module) {
        moduleRepository.save(module);
    }

    public Optional<Module> getModule(String moduleId) {
        return moduleRepository.findById(moduleId);
    }
}
