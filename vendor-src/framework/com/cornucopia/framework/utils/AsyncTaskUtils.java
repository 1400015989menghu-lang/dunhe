/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class AsyncTaskUtils {
    public static <T> List<T> waitAllDown(List<Future<T>> asyncTaskList) {
        boolean isNotFinish = true;
        ArrayList<T> resultList = new ArrayList<T>();
        while (isNotFinish) {
            Future asyncTask = asyncTaskList.stream().filter(vo -> !vo.isDone() || vo.isCancelled()).findAny().orElse(null);
            if (asyncTask != null) continue;
            isNotFinish = false;
        }
        for (Future<T> asyncResult : asyncTaskList) {
            try {
                if (!asyncResult.isDone()) continue;
                resultList.add(asyncResult.get());
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
            catch (ExecutionException e) {
                e.printStackTrace();
            }
        }
        return resultList;
    }
}

