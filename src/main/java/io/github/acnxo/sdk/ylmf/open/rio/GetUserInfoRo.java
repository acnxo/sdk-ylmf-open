package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * GetUserInfoRo
 *
 * 获取用户空间和vip信息 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */

public class GetUserInfoRo {

    /** 用户ID */
    @JsonProperty("user_id")
    private Long userId;

    /** 用户名称 */
    @JsonProperty("user_name")
    private String userName;

    /** 小尺寸用户头像 */
    @JsonProperty("user_face_s")
    private String userFaceS;

    /** 中尺寸用户头像 */
    @JsonProperty("user_face_m")
    private String userFaceM;

    /** 大尺寸用户头像 */
    @JsonProperty("user_face_l")
    private String userFaceL;

    /** 用户空间信息 */
    @JsonProperty("rt_space_info")
    private Object rtSpaceInfo;

    /** 用户总空间 */
    @JsonProperty("all_total")
    private SpaceInfo allTotal;

    /** 用户剩余空间 */
    @JsonProperty("all_remain")
    private SpaceInfo allRemain;

    /** 用户已使用空间 */
    @JsonProperty("all_use")
    private SpaceInfo allUse;

    /** 用户 vip 等级信息 */
    @JsonProperty("vip_info")
    private VipInfo vipInfo;


    public static class SpaceInfo {

        /** 空间大小(字节) */
        private Integer size;

        /** 空间大小(格式化) */
        @JsonProperty("size_format")
        private String sizeFormat;

        public Integer getSize() {
            return size;
        }

        public void setSize(Integer size) {
            this.size = size;
        }

        public String getSizeFormat() {
            return sizeFormat;
        }

        public void setSizeFormat(String sizeFormat) {
            this.sizeFormat = sizeFormat;
        }
    }


    public static class VipInfo {

        /** vip 等级名称；原石会员、尝鲜VIP、体验VIP、月费VIP、年费VIP、年费VIP高级版、年费VIP特级版、超级VIP、长期VIP */
        @JsonProperty("level_name")
        private String levelName;

        /** 过期时间戳 */
        private Long expire;

        public String getLevelName() {
            return levelName;
        }

        public void setLevelName(String levelName) {
            this.levelName = levelName;
        }

        public Long getExpire() {
            return expire;
        }

        public void setExpire(Long expire) {
            this.expire = expire;
        }
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserFaceS() {
        return userFaceS;
    }

    public void setUserFaceS(String userFaceS) {
        this.userFaceS = userFaceS;
    }

    public String getUserFaceM() {
        return userFaceM;
    }

    public void setUserFaceM(String userFaceM) {
        this.userFaceM = userFaceM;
    }

    public String getUserFaceL() {
        return userFaceL;
    }

    public void setUserFaceL(String userFaceL) {
        this.userFaceL = userFaceL;
    }

    public Object getRtSpaceInfo() {
        return rtSpaceInfo;
    }

    public void setRtSpaceInfo(Object rtSpaceInfo) {
        this.rtSpaceInfo = rtSpaceInfo;
    }

    public SpaceInfo getAllTotal() {
        return allTotal;
    }

    public void setAllTotal(SpaceInfo allTotal) {
        this.allTotal = allTotal;
    }

    public SpaceInfo getAllRemain() {
        return allRemain;
    }

    public void setAllRemain(SpaceInfo allRemain) {
        this.allRemain = allRemain;
    }

    public SpaceInfo getAllUse() {
        return allUse;
    }

    public void setAllUse(SpaceInfo allUse) {
        this.allUse = allUse;
    }

    public VipInfo getVipInfo() {
        return vipInfo;
    }

    public void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }


}
