/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.salary.po.SalaryEmployee
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.salary.po.SalaryEmployee;
import com.cornucopia.orm.dao.SalaryEmployeeMapper;
import com.cornucopia.service.SalaryEmployeeService;
import org.springframework.stereotype.Service;

@Service
public class SalaryEmployeeServiceImpl
extends ServiceImpl<SalaryEmployeeMapper, SalaryEmployee>
implements SalaryEmployeeService {
}

