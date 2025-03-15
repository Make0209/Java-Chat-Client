package com.qq.common;

/**
 * 功能：该接口负责管理一些需要比较的静态属性
 */
public interface MessageType {
    /**
     * 功能：该属性表示登录成功
     */
    String MESSAGE_LOGIN_SUCCEED = "1";
    /**
     * 功能：该属性表示登录失败
     */
    String MESSAGE_LOGIN_FAILED = "2";
    /**
     * 功能：该属性表示此消息为普通消息
     */
    String MESSAGE_COMM_MES = "3";
    /**
     * 功能：该属性表示客户端请求在线用户列表
     */
    String MESSAGE_GET_ONLINE_USERS = "4";
    /**
     * 功能：该属性表示服务器返回用户列表
     */
    String MESSAGE_RET_ONLINE_USERS = "5";
    /**
     * 功能：该属性表示服务器或者客户端退出
     */
    String MESSAGE_CLIENT_EXIT = "6";
    /**
     * 功能：该属性表示该消息为群发消息
     */
    String MESSAGE_MASS_MES = "7";
    /**
     * 功能：该属性表示该消息为发送文本类型文件
     */
    String MESSAGE_SEND_TEXT_FILE_MES = "8";
    /**
     * 功能：该属性表示该消息为发送二进制类型文件
     */
    String MESSAGE_SEND_BINARY_FILE_MES = "9";
}
