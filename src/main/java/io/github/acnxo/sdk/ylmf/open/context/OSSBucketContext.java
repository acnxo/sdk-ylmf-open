package io.github.acnxo.sdk.ylmf.open.context;

/**
 * OSSBucketContext
 *
 * @author CNXNC
 * @since 20260823
 */
public class OSSBucketContext {

    private String bucket;
    private String object;
    private String key;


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

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
