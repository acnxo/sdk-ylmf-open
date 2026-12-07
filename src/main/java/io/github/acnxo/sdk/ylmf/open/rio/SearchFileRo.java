package io.github.acnxo.sdk.ylmf.open.rio;

import io.github.acnxo.sdk.ylmf.open.model.SearchFileItem;
import lombok.Data;

import java.util.List;

/**
 * SearchFileRo
 *
 * 文件搜索 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class SearchFileRo {

    /** 搜索符合条件的文件(夹)总数 */
    private Integer count;

    /** 文件(夹)列表 */
    private List<SearchFileItem> data;

    /** 分页获取值 */
    private Integer limit;

    /** 偏移值 */
    private Integer offset;

}
