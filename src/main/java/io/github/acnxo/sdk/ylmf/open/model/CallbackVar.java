package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * CallbackVar
 *
 * @Author: ACANX
 * @CreatedAt: 2025-06-12
 */
@JsonPropertyOrder({"bucket", "object", "size", "sha1", "pickCode", "userId", "behaviorType", "source", "target", "taskUid"})
public class CallbackVar {

    @JsonProperty("x:bucket")
    private String bucket;

    @JsonProperty("x:object")
    private String object;

    @JsonProperty("x:size")
    private String size;

    @JsonProperty("x:sha1")
    private String sha1;

    @JsonProperty("x:pick_code")
    private String pickCode;

    @JsonProperty("x:user_id")
    private String userId;

    @JsonProperty("x:behavior_type")
    private String behaviorType;

    @JsonProperty("x:source")
    private String source;

    @JsonProperty("x:target")
    private String target;

    @JsonProperty("x:task_uid")
    private String taskUid;


    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSha1() {
        return sha1;
    }

    public void setSha1(String sha1) {
        this.sha1 = sha1;
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(String behaviorType) {
        this.behaviorType = behaviorType;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getTaskUid() {
        return taskUid;
    }

    public void setTaskUid(String taskUid) {
        this.taskUid = taskUid;
    }
}
