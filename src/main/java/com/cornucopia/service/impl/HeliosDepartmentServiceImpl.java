/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.helios.po.HeliosDepartment
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.helios.po.HeliosDepartment;
import com.cornucopia.orm.dao.HeliosDepartmentMapper;
import com.cornucopia.service.HeliosDepartmentService;
import org.springframework.stereotype.Service;

@Service
public class HeliosDepartmentServiceImpl
extends ServiceImpl<HeliosDepartmentMapper, HeliosDepartment>
implements HeliosDepartmentService {
}

