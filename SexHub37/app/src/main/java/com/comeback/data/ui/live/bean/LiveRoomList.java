package com.comeback.data.ui.live.bean;

import com.comeback.data.ui.main.bean.BaseBean;

import java.util.List;

//import p090g.p135e.p136a.p137f.BaseBean;

/* renamed from: com.comeback.data.ui.live.bean.LiveRoomList */
/* loaded from: classes.dex */
public class LiveRoomList extends BaseBean {
    public DataBean data;

    /* renamed from: com.comeback.data.ui.live.bean.LiveRoomList$DataBean */
    /* loaded from: classes.dex */
    public class DataBean {
        public List<RoomList> lists;
        public final LiveRoomList this$0;

        /* renamed from: com.comeback.data.ui.live.bean.LiveRoomList$DataBean$RoomList */
        /* loaded from: classes.dex */
        public class RoomList {
            public String img;
            public String play_url;
            public final DataBean this$1;
            public String title;

            public RoomList(DataBean dataBean) {
                this.this$1 = dataBean;
            }

            public String getImage() {
                return this.img;
            }

            public String getPlay_url() {
                return this.play_url;
            }

            public String getTitle() {
                return this.title;
            }

            public void setImage(String str) {
                this.img = str;
            }

            public void setPlay_url(String str) {
                this.play_url = str;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }

        public DataBean(LiveRoomList liveRoomList) {
            this.this$0 = liveRoomList;
        }

        public List<RoomList> getLists() {
            return this.lists;
        }

        public void setLists(List<RoomList> list) {
            this.lists = list;
        }
    }

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }
}
