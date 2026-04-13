/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Component
 */
package com.cornucopia.task;

import com.cornucopia.service.SyncService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SyncTask {
    private static final Logger log = LoggerFactory.getLogger(SyncTask.class);
    @Autowired
    private SyncService syncService;
    @Value(value="${spring.profiles.active}")
    private String env;
    int i;

    @Scheduled(cron="0 0 0/1 * * ?")
    public void execute() {
        if (this.env.equals("prod")) {
            log.info("thread id:{},SyncTask execute times:{}", (Object)Thread.currentThread().getId(), (Object)(++this.i));
            try {
                this.syncService.syncDepartmentToDB();
            }
            catch (Exception e) {
                log.error(e.getMessage());
            }
            try {
                this.syncService.syncEmployeeToDB();
            }
            catch (Exception e) {
                log.error(e.getMessage());
            }
            try {
                this.syncService.syncCurrMonthTravelToSalary();
            }
            catch (Exception e) {
                log.error(e.getMessage());
            }
        }
    }
}

