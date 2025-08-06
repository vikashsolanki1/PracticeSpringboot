package com.practice.demo.Service;

import com.practice.demo.Entity.Dept;
import com.practice.demo.Repo.DeptRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class DeptmntService implements DeptSrvc{
    @Autowired
    private DeptRepo dptrpo;

    @Override
    public Dept updateDepartment(Long deptId, Dept dept) {
        Dept dp=dptrpo.findById(deptId).get();
        if(Objects.nonNull(dp.getDeptName()) &&
                !"".equalsIgnoreCase(dept.getDeptName())) {
            dp.setDeptName(dept.getDeptName());
        }
        if(Objects.nonNull(dept.getDeptCode()) &&
                !"".equalsIgnoreCase(dept.getDeptCode())) {
            dp.setDeptCode(dept.getDeptCode());
        }
        if(Objects.nonNull(dept.getDeptAdd()) &&
                !"".equalsIgnoreCase(dept.getDeptAdd())) {
            dp.setDeptAdd(dept.getDeptAdd());
        }

        return dptrpo.save(dp);
    }

    @Override
    public Dept getDept(Dept dp) {
        return dptrpo.save(dp);
    }

    @Override
    public Dept getDeptById(Long deptId) {
        return dptrpo.findById(deptId).get();
    }

    @Override
    public void deleteDeptById(Long deptId) {
        dptrpo.deleteById(deptId);
    }
}
