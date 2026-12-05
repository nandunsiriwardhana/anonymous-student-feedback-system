
package com.mycompany.companycfeedbacksystem;

import com.mycompany.model.Module;
import com.mycompany.service.ModuleService;

import java.util.Optional;

public class RepositoryTest {

    public static void main(String[] args) {

        ModuleService service = new ModuleService();

        Optional<Module> result = service.getModule("MTEST01");

        if (result.isPresent()) {

            Module module = result.get();

            System.out.println("Module retrieved through service!");
            System.out.println("ID: " + module.getModuleId());
            System.out.println("Code: " + module.getModuleCode());
            System.out.println("Name: " + module.getModuleName());

        } else {
            System.out.println("Module not found.");
        }
    }
}
