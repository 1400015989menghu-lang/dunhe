/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.salary.po.SalaryDepartment
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.salary.po.SalaryDepartment;
import com.cornucopia.orm.dao.SalaryDepartmentMapper;
import com.cornucopia.service.SalaryDepartmentService;
import org.springframework.stereotype.Service;

@Service
public class SalaryDepartmentServiceImpl
extends ServiceImpl<SalaryDepartmentMapper, SalaryDepartment>
implements SalaryDepartmentService {
}

