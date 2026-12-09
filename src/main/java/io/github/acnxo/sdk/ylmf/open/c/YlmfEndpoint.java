package io.github.acnxo.sdk.ylmf.open.c;

/**
 * YlmfEndpoint
 *
 * API参考文档  <a href="https://www.yuque.com/115yun/open">115yun/open</a>
 *
 *  @author CNXNC
 * @since 20251226
 */
public class YlmfEndpoint {
    /** API域  */
    public static final String API_BASE_DOMAIN_QRCODE = "https://qrcodeapi.115.com";
    /**
     * 轮询二维码扫描状态：<a href="https://qrcodeapi.115.com/get/status/">/get/status/</a>
     *
     * <p>结尾的 {@code /} 不可省略：115 服务端要求该路径带尾斜杠，
     * 缺少时（{@code /get/status?uid=..&time=..&sign=..}）返回 404。</p>
     */
    public static final String URL_GET_QRCODE_STATUS = API_BASE_DOMAIN_QRCODE + "/get/status/";

    /** API域  */
    public static final String API_BASE_DOMAIN_PASSPORT = "https://passportapi.115.com";

    /** 刷新token  */
    public static final String URL_OPEN_REFRESH_TOKEN = API_BASE_DOMAIN_PASSPORT + "/open/refreshToken";
    public static final String URL_OPEN_AUTH_DEVICE_CODE = API_BASE_DOMAIN_PASSPORT + "/open/authDeviceCode";
    public static final String URL_OPEN_DEVICE_CODE_TO_TOKEN = API_BASE_DOMAIN_PASSPORT + "/open/deviceCodeToToken";
    public static final String URL_OPEN_AUTH_CODE_TO_TOKEN = API_BASE_DOMAIN_PASSPORT + "/open/authCodeToToken";
// "https://passportapi.115.com/open/authCodeToToken"

    /** API域  */
    public static final String API_BASE_DOMAIN = "https://proapi.115.com";
    /** 用户信息  */
    public static final String URL_OPEN_USER_INFO = API_BASE_DOMAIN + "/open/user/info";
    /**  文件上传  */
    /** <a href="https://www.yuque.com/115yun/open/kzacvzl0g7aiyyn4">获取文件上传的token</a>   */
    public static final String URL_OPEN_UPLOAD_GET_TOKEN = API_BASE_DOMAIN + "/open/upload/get_token";

    /** <a href="https://www.yuque.com/115yun/open/ul4mrauo5i2uza0q">文件上传的上传初始化</a>   */
    public static final String URL_OPEN_UPLOAD_INIT = API_BASE_DOMAIN + "/open/upload/init";

    /** <a href="https://www.yuque.com/115yun/open/tzvi9sbcg59msddz">断点续传上传续传调度</a>   */
    public static final String URL_OPEN_UPLOAD_RESUME = API_BASE_DOMAIN + "/open/upload/resume";

    /** <a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a> 文件清单  */
    public static final String URL_OPEN_USER_FILE_FILES = API_BASE_DOMAIN + "/open/ufile/files";

    /** <a href="https://www.yuque.com/115yun/open/vc6fhi2mrkenmav2">移动文件</a>    */
    public static final String URL_OPEN_USER_FILE_MOVE = API_BASE_DOMAIN + "/open/ufile/move";


    /**  <a href="https://www.yuque.com/115yun/open/rl8zrhe2nag21dfw">获取文件(夹)详情</a>    */
    public static final String URL_OPEN_FOLDER_GET_INFO = API_BASE_DOMAIN + "/open/folder/get_info";

    /** <a href="https://www.yuque.com/115yun/open/ft2yelxzopusus38">文件搜索</a> */
    public static final String URL_OPEN_UFILE_SEARCH = API_BASE_DOMAIN + "/open/ufile/search";

    /**   <a href="https://www.yuque.com/115yun/open/qur839kyx9cgxpxi">新建文件夹</a>   */
    public static final String URL_OPEN_FOLDER_ADD = API_BASE_DOMAIN + "/open/folder/add";

    /** <a href="https://www.yuque.com/115yun/open/lvas49ar94n47bbk">文件复制</a> */
    public static final String URL_OPEN_UFILE_COPY = API_BASE_DOMAIN + "/open/ufile/copy";

    /**  文件下载   */
    /** <a href="https://www.yuque.com/115yun/open/um8whr91bxb5997o">获取文件下载地址</a> */
    public static final String URL_OPEN_UFILE_DOWN_URL = API_BASE_DOMAIN + "/open/ufile/downurl";



    /** <a href="https://www.yuque.com/115yun/open/gyrpw5a0zc4sengm">文件(夹)更新</a> */
    public static final String URL_OPEN_UFILE_UPDATE = API_BASE_DOMAIN + "/open/ufile/update";


    /** <a href="https://www.yuque.com/115yun/open/kt04fu8vcchd2fnb">删除文件</a> */
    public static final String URL_OPEN_UFILE_DELETE = API_BASE_DOMAIN + "/open/ufile/delete";



}
