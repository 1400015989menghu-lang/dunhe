/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.helios.po.HeliosEmployee
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.helios.po.HeliosEmployee;
import com.cornucopia.orm.dao.HeliosEmployeeMapper;
import com.cornucopia.service.HeliosEmployeeService;
import org.springframework.stereotype.Service;

@Service
public class HeliosEmployeeServiceImpl
extends ServiceImpl<HeliosEmployeeMapper, HeliosEmployee>
implements HeliosEmployeeService {
}

