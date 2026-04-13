/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
 *  com.cornucopia.entity.helios.po.HeliosBankAccount
 *  org.springframework.stereotype.Service
 */
package com.cornucopia.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cornucopia.entity.helios.po.HeliosBankAccount;
import com.cornucopia.orm.dao.HeliosBankAccountMapper;
import com.cornucopia.service.HeliosBankAccountService;
import org.springframework.stereotype.Service;

@Service
public class HeliosBankAccountServiceImpl
extends ServiceImpl<HeliosBankAccountMapper, HeliosBankAccount>
implements HeliosBankAccountService {
}

