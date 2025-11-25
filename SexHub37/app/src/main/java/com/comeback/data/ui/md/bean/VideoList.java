package com.comeback.data.ui.md.bean;

import com.comeback.data.ui.main.bean.BaseBean;

import java.util.List;



/* renamed from: com.comeback.data.ui.md.bean.VideoList */
/* loaded from: classes.dex */
public class VideoList extends BaseBean {
    public int current_page;
    public List<DataEntity> data;
    public int last_page;
    public int per_page;
    public int total;

    /* renamed from: com.comeback.data.ui.md.bean.VideoList$DataEntity */
    /* loaded from: classes.dex */
    public class DataEntity {
        public int comefrom;
        public String comefrom_title;
        public String description;

        /* renamed from: id */
        public int f3050id;
        public int is_bloger;
        public int is_vip;
        public String panorama;
        public String preview;
        public int status;
        public List<TagsEntity> tags;
        public String test_video_url;
        public final VideoList this$0;
        public String thumb;
        public String title;
        public int try_second;
        public String video_url;

        /* renamed from: com.comeback.data.ui.md.bean.VideoList$DataEntity$TagsEntity */
        /* loaded from: classes.dex */
        public class TagsEntity {

            /* renamed from: id */
            public int f3051id;
            public String name;
            public final DataEntity this$1;

            public TagsEntity(DataEntity dataEntity) {
                this.this$1 = dataEntity;
            }

            public int getId() {
                return this.f3051id;
            }

            public String getName() {
                return this.name;
            }

            public void setId(int i) {
                this.f3051id = i;
            }

            public void setName(String str) {
                this.name = str;
            }
        }

        public DataEntity(VideoList videoList) {
            this.this$0 = videoList;
        }

        public int getComefrom() {
            return this.comefrom;
        }

        public String getComefrom_title() {
            return this.comefrom_title;
        }

        public String getDescription() {
            return this.description;
        }

        public int getId() {
            return this.f3050id;
        }

        public int getIs_bloger() {
            return this.is_bloger;
        }

        public int getIs_vip() {
            return this.is_vip;
        }

        public String getPanorama() {
            return this.panorama;
        }

        public String getPreview() {
            return this.preview;
        }

        public int getStatus() {
            return this.status;
        }

        public List<TagsEntity> getTags() {
            return this.tags;
        }

        public String getTest_video_url() {
            return this.test_video_url;
        }

        public String getThumb() {
            return this.thumb;
        }

        public String getTitle() {
            return this.title;
        }

        public int getTry_second() {
            return this.try_second;
        }

        public String getVideo_url() {
            return this.video_url;
        }

        public void setComefrom(int i) {
            this.comefrom = i;
        }

        public void setComefrom_title(String str) {
            this.comefrom_title = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setId(int i) {
            this.f3050id = i;
        }

        public void setIs_bloger(int i) {
            this.is_bloger = i;
        }

        public void setIs_vip(int i) {
            this.is_vip = i;
        }

        public void setPanorama(String str) {
            this.panorama = str;
        }

        public void setPreview(String str) {
            this.preview = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setTags(List<TagsEntity> list) {
            this.tags = list;
        }

        public void setTest_video_url(String str) {
            this.test_video_url = str;
        }

        public void setThumb(String str) {
            this.thumb = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setTry_second(int i) {
            this.try_second = i;
        }

        public void setVideo_url(String str) {
            this.video_url = str;
        }
    }

    public int getCurrent_page() {
        return this.current_page;
    }

    public List<DataEntity> getData() {
        return this.data;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public int getTotal() {
        return this.total;
    }

    public void setCurrent_page(int i) {
        this.current_page = i;
    }

    public void setData(List<DataEntity> list) {
        this.data = list;
    }

    public void setLast_page(int i) {
        this.last_page = i;
    }

    public void setPer_page(int i) {
        this.per_page = i;
    }

    public void setTotal(int i) {
        this.total = i;
    }
}
