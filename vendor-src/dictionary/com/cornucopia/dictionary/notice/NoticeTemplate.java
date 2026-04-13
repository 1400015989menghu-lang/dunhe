/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.notice;

import com.cornucopia.dictionary.notice.MsgType;
import com.cornucopia.dictionary.notice.NoticePriority;
import com.cornucopia.dictionary.notice.NoticeType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public enum NoticeTemplate {
    Operation_Login(1, "\u6b22\u8fce\u4f7f\u7528${applicationName}\uff0c\u60a8\u7684\u9a8c\u8bc1\u7801\u4e3a${code}\uff0c10\u5206\u949f\u5185\u6709\u6548\u3002\u5982\u975e\u672c\u4eba\u64cd\u4f5c\uff0c\u8bf7\u5ffd\u7565\u3002\u3010${applicationName}\u3011", MsgType.VERIFICATION_CODE, NoticePriority.First, NoticeType.SMS),
    Operation_FindPassword(2, "\u60a8\u7684\u9a8c\u8bc1\u7801\u4e3a${code}\uff0c1\u5206\u949f\u5185\u6709\u6548\u3002\u5982\u975e\u672c\u4eba\u64cd\u4f5c\uff0c\u8bf7\u5ffd\u7565\u3002\u3010${applicationName}\u3011", MsgType.VERIFICATION_CODE, NoticePriority.First, NoticeType.SMS),
    Operation_PaySuccess(3, "\u60a8\u597d\uff0c\u60a8\u5df2\u4e0b\u5355\u6210\u529f\uff0c\u8ba2\u5355\u53f7\uff1a${transOrderCode}\u3002\u3010${applicationName}\u3011", MsgType.NOTIFY_MESSAGE, NoticePriority.First, NoticeType.SMS),
    Operation_PayNotice(4, "\u60a8\u597d\uff0c\u5ba2\u6237${userName}\u5df2\u6210\u529f\u4e0b\u5355\uff0c\u8ba2\u5355\u53f7\uff1a${transOrderCode}\uff0c\u8bf7\u53ca\u65f6\u5904\u7406\u3002\u3010${applicationName}\u3011", MsgType.NOTIFY_MESSAGE, NoticePriority.First, NoticeType.SMS);

    private int code;
    private String content;
    private List<NoticeType> noticeTypeList = new ArrayList<NoticeType>();
    private MsgType msgType;
    private NoticePriority noticePriority;

    private NoticeTemplate(int code, MsgType msgType, NoticePriority noticePriority) {
        this.code = code;
        this.msgType = msgType;
        this.noticePriority = noticePriority;
    }

    private NoticeTemplate(int code, String content, MsgType msgType, NoticePriority noticePriority, NoticeType ... noticeType) {
        this.code = code;
        this.content = content;
        this.msgType = msgType;
        this.noticePriority = noticePriority;
        for (NoticeType nt : noticeType) {
            this.noticeTypeList.add(nt);
        }
    }

    public int getCode() {
        return this.code;
    }

    public String getContent() {
        return this.content;
    }

    public List<NoticeType> getNoticeTypeList() {
        return this.noticeTypeList;
    }

    public MsgType getMsgType() {
        return this.msgType;
    }

    public static NoticeTemplate getEnum(int code) {
        Optional<NoticeTemplate> findFirst = Arrays.stream(NoticeTemplate.values()).filter(ct -> ct.getCode() == code).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public NoticePriority getNoticePriority() {
        return this.noticePriority;
    }

    public static boolean contains(int code) {
        return Arrays.stream(NoticeTemplate.values()).anyMatch(nt -> nt.getCode() == code);
    }
}

