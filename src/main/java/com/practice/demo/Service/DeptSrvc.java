package com.practice.demo.Service;

import com.practice.demo.Entity.Dept;

public interface DeptSrvc {


    public  Dept updateDepartment(Long deptId, Dept department);

    public Dept getDept(Dept dp);

    public Dept getDeptById(Long deptId);

   public void deleteDeptById(Long deptId);
}
