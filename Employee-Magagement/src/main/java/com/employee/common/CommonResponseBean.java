package com.employee.common;

public class CommonResponseBean {

    private boolean status;
    private Integer statusCode;
    private String errMsg;
    private Object data;

    public CommonResponseBean() {
    }

    public CommonResponseBean(boolean status, Integer statusCode, String errMsg, Object data) {
        this.status = status;
        this.statusCode = statusCode;
        this.errMsg = errMsg;
        this.data = data;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getErrMsg() {
        return errMsg;
    }

    public void setErrMsg(String errMsg) {
        this.errMsg = errMsg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

}