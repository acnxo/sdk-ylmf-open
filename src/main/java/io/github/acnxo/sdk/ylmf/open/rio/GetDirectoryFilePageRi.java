package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetDirectoryFilePageRi
 *
 * @author CNXNC
 * @since 20260818
 */
@Data
public class GetDirectoryFilePageRi {


    /** 115 开放平台 access_token */
    private String accessToken;

    /*************************************  以下为查询参数 **************************************************/

    /** 目录ID，对应 parent_id */
    private String cid;

    /** 文件类型；1.文档；2.图片；3.音乐；4.视频；5.压缩；6.应用；7.书籍 */
    private String type;

    /** 查询数量，默认 20，最大 1150 */
    private String limit;

    /** 查询起始位，默认 0 */
    private String offset;

    /** 文件后缀名 */
    private String suffix;

    /** 排序，1：升序 0：降序 */
    private String asc;

    /** 排序字段，file_name：文件名；file_size：文件大小；user_utime：更新时间；file_type：文件类型 */
    private String o;

    /** 筛选文件时，是否显示文件夹；1:要展示文件夹 0 不展示 */
    private String stdir;

    /** 筛选星标文件，1:是 0 全部 */
    private String star;

    /** 是否只显示当前文件夹内文件 */
    private String cur;

    /** 是否显示目录；0 或 1，默认为 0 */
    private String showDir;

    /*************************************  以上为查询参数 **************************************************/

//    @Deprecated
//    private Map<String, String> params;

//    @Deprecated
//    private ListDirectoryFilesParam listDirectoryFilesParam;


    public GetDirectoryFilePageRi() {

    }


}
