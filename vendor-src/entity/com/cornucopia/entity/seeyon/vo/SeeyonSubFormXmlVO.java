/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.seeyon.vo;

import java.util.List;

public class SeeyonSubFormXmlVO {
    private String definitions;
    private List<List<String>> rows;

    public String getDefinitions() {
        return this.definitions;
    }

    public List<List<String>> getRows() {
        return this.rows;
    }

    public void setDefinitions(String definitions) {
        this.definitions = definitions;
    }

    public void setRows(List<List<String>> rows) {
        this.rows = rows;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonSubFormXmlVO)) {
            return false;
        }
        SeeyonSubFormXmlVO other = (SeeyonSubFormXmlVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$definitions = this.getDefinitions();
        String other$definitions = other.getDefinitions();
        if (this$definitions == null ? other$definitions != null : !this$definitions.equals(other$definitions)) {
            return false;
        }
        List<List<String>> this$rows = this.getRows();
        List<List<String>> other$rows = other.getRows();
        return !(this$rows == null ? other$rows != null : !((Object)this$rows).equals(other$rows));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SeeyonSubFormXmlVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $definitions = this.getDefinitions();
        result = result * 59 + ($definitions == null ? 43 : $definitions.hashCode());
        List<List<String>> $rows = this.getRows();
        result = result * 59 + ($rows == null ? 43 : ((Object)$rows).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonSubFormXmlVO(definitions=" + this.getDefinitions() + ", rows=" + this.getRows() + ")";
    }
}

