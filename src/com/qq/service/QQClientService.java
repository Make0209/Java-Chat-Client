package com.qq.service;

import com.qq.common.Message;
import com.qq.common.MessageType;
import com.qq.common.User;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;

public class QQClientService {
    private final User user  = new User();

    /**
     * 功能：判断登陆状态，若登录成功，将会启动一个线程维持与服务器的通信，同时会将线程添加到HashMap中
     * @param userId
     * @param passwd
     * @return 登陆成功返回true 失败返回false
     */
    public boolean login(String userId, String passwd) {
        user.setUserId(userId);
        user.setPasswd(passwd);
        Socket socket;
        ObjectOutputStream objectOutputStream;
        ObjectInputStream objectInputStream;
        boolean confirm = false;
        try {
            //连接到服务器
            socket = new Socket("192.168.1.192", 8888);
            //向服务器发送user对象，其中包含id和密码
            objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectOutputStream.writeObject(user);
            objectOutputStream.flush();
            //接收服务器返回信息
            objectInputStream = new ObjectInputStream(socket.getInputStream());
            try {
                //将返回的消息转换类型并判断是否登录成功
                Message loginConfirmation = (Message) objectInputStream.readObject();
                //通过返回消息中的MesType来判断是否登录成功
                if (loginConfirmation.getMesType().equals(MessageType.MESSAGE_LOGIN_SUCCEED)) {
                    //登录成功后创建线程并添加到集合中
                    ClientConnectServerThread clientConnectServerThread = new ClientConnectServerThread(socket);
                    clientConnectServerThread.start();
                    ManageClientThread.addClient(userId, clientConnectServerThread);
                    confirm = true;
                } else {
                    socket.close();
                }
            } catch (ClassNotFoundException e) {
                System.out.println("接收服务器登录验证结果时出现错误！" + e.getMessage());
            }
        } catch (IOException e) {
            System.out.println("连接服务器时出现错误！" + e.getMessage());
        }
        return confirm;
    }
}
