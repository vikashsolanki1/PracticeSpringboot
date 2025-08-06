package com.practice.demo.Controller;
import com.practice.demo.Entity.Dept;
import com.practice.demo.Service.DeptSrvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class DeptController {
    @Autowired
    private DeptSrvc ds;
    @PostMapping("/saveDept")
    public Dept getDept(@RequestBody Dept dp){
        return ds.getDept(dp);

    }
    @GetMapping("/dept/{id}")
    public Dept getDeptById(@PathVariable("id") Long deptId)
    {
  return ds.getDeptById(deptId);
    }

    @DeleteMapping("/dept/{id}")
    public String deleteDeptById(@PathVariable("id") Long deptId) {
        ds.deleteDeptById(deptId);
        return "Department deleted Successfully!!";
    }

    // Updation in dept

    @PutMapping("/dept/{id}")
    public Dept updateDepartment(@PathVariable("id") Long deptId,
                                       @RequestBody Dept department) {
        return ds.updateDepartment(deptId,department);
    }

}
