package com.comeback.data.ui.main.bean;

import android.content.Context;

import com.comeback.data.App;


import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;



/* renamed from: com.comeback.data.ui.main.bean.ConfigBean */
/* loaded from: classes.dex */
public class ConfigBean extends BaseBean {
    public List<C1480AD> banner;
    public ChannelConfig config;
    public String dialogNotice;
    public List<HomeBean> extra;
    public boolean force;
    public String iosShare;
    public List<String> lanzou;
    public C1480AD launch;
    public List<C1480AD> launchs;
    public List<String> newShareTexts;
    public List<String> newUrls;
    public String notice;
    public int noticeNo;
    public String shareText;
    public List<String> shareTexts;
    public InstallTask task;
    public List<InstallTask> tasks;
    public String updateNotice;
    public String updateUrl;
    public List<String> updateUrls;
    public String version;
    public int versionNo;

    public static ConfigBean getTestData() {
        ConfigBean configBean = new ConfigBean();
        configBean.setNotice("虾米TV&nbsp;\n<br>————————————❤️\n<br>热门‼️直播‼️看片‼️分类‼️视频‼️‼️搜索\n<br>全新上线，下载就送永久VIP\n<br>免费下载，全部免费观看\n<br>亚洲福利导航汇集-各种资源\n<br>虾米AV邮箱： asds@gmail.com\n<br>\n<br>\n<br>&nbsp;虾米AV官网&nbsp;\n<br>&nbsp;安卓地址: &nbsp;https://www.baidu.com\n<br>&nbsp;苹果地址: &nbsp;http://xiamiav.com");
        configBean.setNoticeNo(100);
        configBean.setVersion("你正在使用的 App 疑似是非法破解的版本，非法破解版可能会被恶意植入病毒，请谨慎使用。<br><br>我们的 App不含任何侵犯用户隐私的代码，也不会包含任何流氓功能，请放心使用。<br><br>你可以通过以下几个渠道下载正版：<br><br>2.加入telegram群获取下载链接<br> https://t.me/sexyhub888<br><br>3.网盘下载<br> https://xyz6969.lanzoui.com/s/home2  <br><br> https://xyz6969.lanzoui.com/s/home3  <br><br> https://xyz6969.lanzoui.com/s/home4  <br><br> https://xyz6969.lanzoui.com/s/home5");
        configBean.setVersionNo(100);
        C1480AD c1480ad = new C1480AD();
        c1480ad.setImage("http://xiamivideo.b-cdn.net/file/xiamivideo/jpg/azp515/47123/0.jpg");
        c1480ad.setTargetUrl("https://www.baidu.com");
        configBean.setLaunch(c1480ad);
        ArrayList arrayList = new ArrayList();
        C1480AD c1480ad2 = new C1480AD();
        c1480ad2.setImage("https://pic.1024av.cc/201907/38/85d26c23170bf560c1542c3735c7bf38.jpg");
        c1480ad2.setTargetUrl("https://www.baidu.com");
        arrayList.add(c1480ad2);
        C1480AD c1480ad3 = new C1480AD();
        c1480ad3.setImage("https://pic.1024av.cc/201911/30/55dde4cb02eba60288faa4ec41c8db30.jpg");
        c1480ad3.setTargetUrl("https://www.baidu.com");
        arrayList.add(c1480ad3);
        C1480AD c1480ad4 = new C1480AD();
        c1480ad4.setImage("https://pic.1024av.cc/201905/0f/15ce714b49156f6430df0078e390270f.jpg");
        c1480ad4.setTargetUrl("https://www.baidu.com");
        arrayList.add(c1480ad4);
        C1480AD c1480ad5 = new C1480AD();
        c1480ad5.setImage("https://pic.1024av.cc/201907/be/05d2f79f6d75f4217d8fc6501b296ebe.jpg");
        c1480ad5.setTargetUrl("https://www.baidu.com");
        arrayList.add(c1480ad5);
        configBean.setBanner(arrayList);
        ArrayList arrayList2 = new ArrayList();
        HomeBean homeBean = new HomeBean();
        homeBean.setIconUrl("https://xm717.com/static/images/logo1.png");
        homeBean.setUrl("https://www.xiamiav.fun");
        homeBean.setType(100);
        homeBean.setDescribe("我是扩展icon");
        homeBean.setName("扩展");
        arrayList2.add(homeBean);
        configBean.setExtra(arrayList2);
        return configBean;
    }

    public static ArrayList<String> m10460j() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i = calendar.get(6);
        int i2 = calendar.get(1);
        ArrayList<String> arrayList = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        sb.append("https://xyz3636.lanzoui.com/s/d");
        sb.append(String.valueOf(i2));
        int i3 = (i / 7) * 2;
        sb.append(i3);
        arrayList.add(sb.toString());
        arrayList.add("https://xyz3636.lanzoui.com/s/d" + String.valueOf(i2) + (i3 + 1));
        return arrayList;
    }

    public List<String> getAllUpdateUrl() {
        List<String> list = this.newUrls;
        if (list == null || list.size() == 0) {
            List<String> list2 = this.lanzou;
            if (list2 == null || list2.size() == 0) {
                ArrayList<String> m10460j = m10460j();
                if (m10460j.size() == 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.updateUrl);
                    return arrayList;
                }
                return m10460j;
            }
            List<String> list3 = this.lanzou;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i = calendar.get(6);
            int i2 = calendar.get(1);
            int i3 = i / 7;
            ArrayList arrayList2 = new ArrayList();
            for (String str : list3) {
                StringBuilder m4432q = new StringBuilder();
                m4432q.append(str);

                m4432q.append("d");
                m4432q.append(String.valueOf(i2));
                int i4 = i3 * 2;
                m4432q.append(i4);
                arrayList2.add(m4432q.toString());
                arrayList2.add(str + "d" + String.valueOf(i2) + (i4 + 1));
            }
            return arrayList2;
        }
        return this.newUrls;
    }

    public List<C1480AD> getBanner() {
        List<C1480AD> list = this.banner;
        return list;
    }

    public ChannelConfig getConfig() {
        return this.config;
    }

    public String getDialogNotice() {
        String str = this.dialogNotice;
        return null;
    }

    public List<HomeBean> getExtra() {
        return this.extra;
    }

    public String getIosShare() {
        return this.iosShare;
    }

    public String getIosShareText() {
        return "\nh5快速访问：" + this.iosShare;
    }

    public List<String> getLanzou() {
        List<String> list = this.lanzou;
        list.add("https://lmrjk.lanzoue.com/b0ez9rqcj");
        return list;
    }

    public C1480AD getLaunch() {
        List<C1480AD> list = this.launchs;
        return (list == null || list.size() == 0) ? this.launch : this.launchs.get(new Random().nextInt(this.launchs.size()));
    }

    public List<C1480AD> getLaunchs() {
        return this.launchs;
    }

    public List<String> getNewShareTexts() {
        return this.newShareTexts;
    }

    public String getNewUrl() {
        List<String> list = this.newUrls;
        if (list == null || list.size() == 0) {
            ArrayList<String> m10460j = m10460j();
            return m10460j.size() != 0 ? m10460j.get(new Random().nextInt(m10460j.size())) : this.updateUrl;
        }
        return this.newUrls.get(new Random().nextInt(this.newUrls.size()));
    }

    public List<String> getNewUrls() {
        return this.newUrls;
    }

    public String getNotice() {
        String str = this.notice;
        return null;
    }

    public int getNoticeNo() {
        int i = this.noticeNo;
        if (i == 100) {
            return -1;
        }
        return i;
    }

    public String getShareText() {
        List<String> list = this.shareTexts;
        if (list == null || list.size() == 0) {
            String str = this.shareText;
            return "https://lmrjk.lanzoue.com/b0ez9rqcj ";
        }
        return this.shareTexts.get(new Random().nextInt(this.shareTexts.size()));
    }

    public String getShareText2() {
        List<String> list = this.newShareTexts;
        return (list == null || list.size() == 0) ? "https://lmrjk.lanzoue.com/b0ez9rqcj" : this.newShareTexts.get(new Random().nextInt(this.newShareTexts.size()));
    }

    public InstallTask getTask() {
        InstallTask installTask = this.task;
        return null;
    }

    public List<InstallTask> getTasks() {
        List<InstallTask> list = this.tasks;
        return null;
    }

    public String getUpdateNotice() {
        String str = this.updateNotice;
        return null;
    }

    public String getUpdateUrl() {
        List<String> list = this.updateUrls;
        if (list == null || list.size() == 0) {
            String str = this.updateUrl;
            return null;
        }
        return this.updateUrls.get(new Random().nextInt(this.updateUrls.size()));
    }

    public String getVersion() {
        String str = this.version;
        return null;
    }

    public int getVersionNo() {
        int i = this.versionNo;
        return 0;
    }

    public boolean isForce() {
        return this.force || getVersionNo() - m10509P(App.f283b) > 30;
    }

    public static int m10509P(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void setBanner(List<C1480AD> list) {
        this.banner = list;
    }

    public void setConfig(ChannelConfig channelConfig) {
        this.config = channelConfig;
    }

    public void setDialogNotice(String str) {
        this.dialogNotice = str;
    }

    public void setExtra(List<HomeBean> list) {
        this.extra = list;
    }

    public void setForce(boolean z) {
        this.force = z;
    }

    public void setIosShare(String str) {
        this.iosShare = str;
    }

    public void setLanzou(List<String> list) {
        this.lanzou = list;
    }

    public void setLaunch(C1480AD c1480ad) {
        this.launch = c1480ad;
    }

    public void setLaunchs(List<C1480AD> list) {
        this.launchs = list;
    }

    public void setNewShareTexts(List<String> list) {
        this.newShareTexts = list;
    }

    public void setNewUrls(List<String> list) {
        this.newUrls = list;
    }

    public void setNotice(String str) {
        this.notice = str;
    }

    public void setNoticeNo(int i) {
        this.noticeNo = i;
    }

    public void setShareText(String str) {
        this.shareText = str;
    }

    public void setTask(InstallTask installTask) {
        this.task = installTask;
    }

    public void setTasks(List<InstallTask> list) {
        this.tasks = list;
    }

    public void setUpdateNotice(String str) {
        this.updateNotice = str;
    }

    public void setUpdateUrl(String str) {
        this.updateUrl = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setVersionNo(int i) {
        this.versionNo = i;
    }
}
