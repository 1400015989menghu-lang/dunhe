/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.helios.po.HeliosCertificateCard
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.helios.po.HeliosCertificateCard;
import com.cornucopia.orm.dao.HeliosCertificateCardMapper;
import com.cornucopia.service.HeliosCertificateCardService;
import org.springframework.stereotype.Service;

@Service
public class HeliosCertificateCardServiceImpl
extends ServiceImpl<HeliosCertificateCardMapper, HeliosCertificateCard>
implements HeliosCertificateCardService {
}

