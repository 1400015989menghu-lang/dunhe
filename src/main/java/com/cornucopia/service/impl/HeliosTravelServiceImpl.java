/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.helios.po.HeliosTravel
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.helios.po.HeliosTravel;
import com.cornucopia.orm.dao.HeliosTravelMapper;
import com.cornucopia.service.HeliosTravelService;
import org.springframework.stereotype.Service;

@Service
public class HeliosTravelServiceImpl
extends ServiceImpl<HeliosTravelMapper, HeliosTravel>
implements HeliosTravelService {
}

