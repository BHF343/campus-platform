package edu.campus.request.domain;

/**
 * 添加一项小组请求类型
 */
public enum RequestType {
    DORM_REPAIR("宿舍报修"),
    CLASSROOM_BORROW("教室借用"),
    LEAVE_REQUEST("请假申请");

    private final String label;

    RequestType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
