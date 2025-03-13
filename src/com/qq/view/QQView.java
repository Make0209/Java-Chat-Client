package com.qq.view;

import com.qq.service.QQClientService;
import com.qq.utils.Utility;

public class QQView {
    private boolean loop = true;

    public static void main(String[] args) {
        new QQView().mainMenu();
    }

    /**
     * 功能：显示主菜单界面
     */
    private void mainMenu() {
        while (loop) {
            System.out.println("---------------欢迎登录网络通信系统---------------");
            System.out.println("\t\t\t\t  1. 登录系统");
            System.out.println("\t\t\t\t  9. 退出系统");
            System.out.print("请输入相应功能序号：");
            int key = Utility.readInt(1);
            switch (key) {
                case 1:
                    System.out.print("请输入账号：");
                    String userId = Utility.readString(50);
                    System.out.print("请输入密码：");
                    String passwd = Utility.readString(50);
                    //等待服务器返回结果来判断是否登录成功，成功就进入二级界面
                    if (new QQClientService().login(userId, passwd)) {
                        System.out.println("欢迎用户：" + userId);
                        while (loop) {
                            System.out.println("---------------网络通信系统二级菜单---------------");
                            System.out.println("用户：" + userId);
                            System.out.println("\t1. 显示在线用户列表");
                            System.out.println("\t2. 群发消息");
                            System.out.println("\t3. 私聊消息");
                            System.out.println("\t4. 发送文件");
                            System.out.println("\t9. 退出系统");

                            System.out.print("请输入相应功能序号：");
                            key = Utility.readInt(1);
                            switch (key) {
                                case 1:
                                    System.out.println("1. 显示在线用户列表");
                                    break;
                                case 2:
                                    System.out.println("2. 群发消息");
                                    break;
                                case 3:
                                    System.out.println("3. 私聊消息");
                                    break;
                                case 4:
                                    System.out.println("4. 发送文件");
                                    break;
                                case 9:
                                    loop = false;
                                    break;
                            }
                        }
                    } else {
                        System.out.println("登录服务器失败！");
                    }
                    break;
                case 9:
                    loop = false;
                    System.out.println("系统退出！");
                    break;
            }
        }
    }
}
