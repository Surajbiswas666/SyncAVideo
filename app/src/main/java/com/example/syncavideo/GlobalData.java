package com.example.syncavideo;

public class GlobalData {

    static String nick = "NoNick";
    static DeviceRole deviceRole;
    static String password;

    enum DeviceRole
    {
        HOST,
        CLIENT
    }
}
