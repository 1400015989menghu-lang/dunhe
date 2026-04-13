/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.hose.req;

public class MessageReq {
    private String action;
    private String actionName;
    private UserInfoDTO userInfo;
    private String flowId;
    private String nodeId;
    private String code;
    private String title;
    private SubmitterIdDTO submitterId;
    private Long submitDate;

    public String getAction() {
        return this.action;
    }

    public String getActionName() {
        return this.actionName;
    }

    public UserInfoDTO getUserInfo() {
        return this.userInfo;
    }

    public String getFlowId() {
        return this.flowId;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public String getCode() {
        return this.code;
    }

    public String getTitle() {
        return this.title;
    }

    public SubmitterIdDTO getSubmitterId() {
        return this.submitterId;
    }

    public Long getSubmitDate() {
        return this.submitDate;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setActionName(String actionName) {
        this.actionName = actionName;
    }

    public void setUserInfo(UserInfoDTO userInfo) {
        this.userInfo = userInfo;
    }

    public void setFlowId(String flowId) {
        this.flowId = flowId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubmitterId(SubmitterIdDTO submitterId) {
        this.submitterId = submitterId;
    }

    public void setSubmitDate(Long submitDate) {
        this.submitDate = submitDate;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessageReq)) {
            return false;
        }
        MessageReq other = (MessageReq)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$submitDate = this.getSubmitDate();
        Long other$submitDate = other.getSubmitDate();
        if (this$submitDate == null ? other$submitDate != null : !((Object)this$submitDate).equals(other$submitDate)) {
            return false;
        }
        String this$action = this.getAction();
        String other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
            return false;
        }
        String this$actionName = this.getActionName();
        String other$actionName = other.getActionName();
        if (this$actionName == null ? other$actionName != null : !this$actionName.equals(other$actionName)) {
            return false;
        }
        UserInfoDTO this$userInfo = this.getUserInfo();
        UserInfoDTO other$userInfo = other.getUserInfo();
        if (this$userInfo == null ? other$userInfo != null : !((Object)this$userInfo).equals(other$userInfo)) {
            return false;
        }
        String this$flowId = this.getFlowId();
        String other$flowId = other.getFlowId();
        if (this$flowId == null ? other$flowId != null : !this$flowId.equals(other$flowId)) {
            return false;
        }
        String this$nodeId = this.getNodeId();
        String other$nodeId = other.getNodeId();
        if (this$nodeId == null ? other$nodeId != null : !this$nodeId.equals(other$nodeId)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        SubmitterIdDTO this$submitterId = this.getSubmitterId();
        SubmitterIdDTO other$submitterId = other.getSubmitterId();
        return !(this$submitterId == null ? other$submitterId != null : !((Object)this$submitterId).equals(other$submitterId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MessageReq;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $submitDate = this.getSubmitDate();
        result = result * 59 + ($submitDate == null ? 43 : ((Object)$submitDate).hashCode());
        String $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        String $actionName = this.getActionName();
        result = result * 59 + ($actionName == null ? 43 : $actionName.hashCode());
        UserInfoDTO $userInfo = this.getUserInfo();
        result = result * 59 + ($userInfo == null ? 43 : ((Object)$userInfo).hashCode());
        String $flowId = this.getFlowId();
        result = result * 59 + ($flowId == null ? 43 : $flowId.hashCode());
        String $nodeId = this.getNodeId();
        result = result * 59 + ($nodeId == null ? 43 : $nodeId.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        SubmitterIdDTO $submitterId = this.getSubmitterId();
        result = result * 59 + ($submitterId == null ? 43 : ((Object)$submitterId).hashCode());
        return result;
    }

    public String toString() {
        return "MessageReq(action=" + this.getAction() + ", actionName=" + this.getActionName() + ", userInfo=" + this.getUserInfo() + ", flowId=" + this.getFlowId() + ", nodeId=" + this.getNodeId() + ", code=" + this.getCode() + ", title=" + this.getTitle() + ", submitterId=" + this.getSubmitterId() + ", submitDate=" + this.getSubmitDate() + ")";
    }

    public static class SubmitterIdDTO {
        private String id;
        private String name;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof SubmitterIdDTO)) {
                return false;
            }
            SubmitterIdDTO other = (SubmitterIdDTO)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$name = this.getName();
            String other$name = other.getName();
            return !(this$name == null ? other$name != null : !this$name.equals(other$name));
        }

        protected boolean canEqual(Object other) {
            return other instanceof SubmitterIdDTO;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            return result;
        }

        public String toString() {
            return "MessageReq.SubmitterIdDTO(id=" + this.getId() + ", name=" + this.getName() + ")";
        }
    }

    public static class UserInfoDTO {
        private String id;
        private String name;
        private String cellphone;
        private String email;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getCellphone() {
            return this.cellphone;
        }

        public String getEmail() {
            return this.email;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setCellphone(String cellphone) {
            this.cellphone = cellphone;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof UserInfoDTO)) {
                return false;
            }
            UserInfoDTO other = (UserInfoDTO)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$name = this.getName();
            String other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
                return false;
            }
            String this$cellphone = this.getCellphone();
            String other$cellphone = other.getCellphone();
            if (this$cellphone == null ? other$cellphone != null : !this$cellphone.equals(other$cellphone)) {
                return false;
            }
            String this$email = this.getEmail();
            String other$email = other.getEmail();
            return !(this$email == null ? other$email != null : !this$email.equals(other$email));
        }

        protected boolean canEqual(Object other) {
            return other instanceof UserInfoDTO;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            String $cellphone = this.getCellphone();
            result = result * 59 + ($cellphone == null ? 43 : $cellphone.hashCode());
            String $email = this.getEmail();
            result = result * 59 + ($email == null ? 43 : $email.hashCode());
            return result;
        }

        public String toString() {
            return "MessageReq.UserInfoDTO(id=" + this.getId() + ", name=" + this.getName() + ", cellphone=" + this.getCellphone() + ", email=" + this.getEmail() + ")";
        }
    }
}

