package com.google.appinventor.components.common;

import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.Texting;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TranslationContainer {
    private Map<String, String> a;

    public TranslationContainer() {
        HashMap map = new HashMap();
        this.a = map;
        map.put("Basic", "基本");
        this.a.put("Media", "媒体");
        this.a.put("Animation", "动画");
        this.a.put("Social", "社交的");
        this.a.put("Sensors", "传感器");
        this.a.put("Screen Arrangement", "屏幕布局");
        this.a.put("LEGO® MINDSTORMS®", "乐高机器人套件®");
        this.a.put("Other stuff", "其他东西");
        this.a.put("Not ready for prime time", "测试中的套件");
        this.a.put("Old stuff", "旧东西");
        this.a.put("Button", "按钮");
        this.a.put("Canvas", "画布");
        this.a.put("CheckBox", "复选框");
        this.a.put("Clock", "时钟");
        this.a.put(Component.LISTVIEW_KEY_IMAGE, "图像");
        this.a.put("Label", "便签");
        this.a.put("ListPicker", "列表选择器");
        this.a.put("PasswordTextBox", "密码框");
        this.a.put("TextBox", "文本框");
        this.a.put("TinyDB", "细小数据库");
        this.a.put("Camcorder", "摄像机");
        this.a.put("Camera", "相机");
        this.a.put("ImagePicker", "画像选择器");
        this.a.put("Player", "播放器");
        this.a.put("Sound", "声音");
        this.a.put("VideoPlayer", "媒体播放器");
        this.a.put("Ball", "球");
        this.a.put("ImageSprite", "图片精灵");
        this.a.put("ContactPicker", "联系信息选择器");
        this.a.put("EmailPicker", "邮件选择器");
        this.a.put("PhoneCall", "电话");
        this.a.put("PhoneNumberPicker", "电话号码选择器");
        this.a.put(Texting.META_DATA_SMS_VALUE, "信息");
        this.a.put("Twitter", "Twitter");
        this.a.put("AccelerometerSensor", "加速度传感器");
        this.a.put("LocationSensor", "位置传感器");
        this.a.put("OrientationSensor", "方向传感器");
        this.a.put("HorizontalArrangement", "水平排列");
        this.a.put("TableArrangement", "表安排");
        this.a.put("VerticalArrangement", "竖向布置");
        this.a.put("NxtColorSensor", "Nxt颜色传感器");
        this.a.put("NxtDirectCommands", "Nxt直接命令");
        this.a.put("NxtDrive", "Nxt驱动");
        this.a.put("NxtLightSensor", "Nxt光传感器");
        this.a.put("NxtSoundSensor", "Nxt声音传感器");
        this.a.put("NxtTouchSensor", "Nxt触摸传感器");
        this.a.put("NxtUltrasonicSensor", "Nxt超声波传感器");
        this.a.put("ActivityStarter", "活动启动");
        this.a.put("BarcodeScanner", "条码扫描器");
        this.a.put(PropertyTypeConstants.PROPERTY_TYPE_BLUETOOTHCLIENT, "蓝牙客户");
        this.a.put("BluetoothServer", "蓝牙服务器");
        this.a.put("Notifier", "通告人");
        this.a.put("SpeechRecognizer", "语音识别");
        this.a.put("TextToSpeech", "文本到语音");
        this.a.put("TinyWebDB", "细小网络数据库");
        this.a.put("Web", "网络");
        this.a.put("FusiontablesControl", "Fusiontables控制");
        this.a.put("GameClient", "游戏客户端");
        this.a.put("SoundRecorder", "声音记录器");
        this.a.put("Voting", "投票");
        this.a.put("WebViewer", "网页浏览器");
    }

    public String getCorrespondingString(String str) {
        return this.a.containsKey(str) ? this.a.get(str) : "Missing name";
    }
}
