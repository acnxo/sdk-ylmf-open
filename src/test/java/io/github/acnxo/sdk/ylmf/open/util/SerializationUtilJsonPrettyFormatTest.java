package io.github.acnxo.sdk.ylmf.open.util;

import org.junit.jupiter.api.Test;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link SerializationUtil#jsonPrettyFormat(String)} 契约测试（下游视角）
 *
 * <p>固定 Jackson 3 美化输出的精确格式契约（期望值经 Jackson 3.2.2 实际输出探测固定，
 * 非猜测）：2 空格缩进、" : " 键值分隔符、数组元素 "[ {" / "} ]" 环绕、空容器 "{ }"/"[ ]"、
 * 标量原样透传、非 ASCII 不转义、幂等性与语义等价；行分隔符跟随平台，断言前统一规范化
 * 为 \n 保证跨平台稳定。异常契约：非法 JSON 抛 StreamReadException、null 入参抛
 * IllegalArgumentException、空/空白输入返回字面量 "null"（MissingNode 语义）。</p>
 *
 * <p>控制台输出约定：每个用例依次打印「用例名 + 测试点 → 输入 → 实际输出（由
 * jsonPrettyFormat 方法内部紧随打印）→ [PASS] 断言结论」，便于人工核对每个契约点。</p>
 *
 * @author CNXNC
 * @since 20260826
 */
class SerializationUtilJsonPrettyFormatTest {

    /** 仅用于测试内重新解析比对（语义等价断言），不启用美化 */
    private final JsonMapper plainMapper = JsonMapper.builder().build();

    // ------------------------------------------------------------------
    // 格式契约（期望值为 Jackson 3.2.2 实测输出）
    // ------------------------------------------------------------------

    /**
     * 用例：典型 ylmf API 响应的精确格式化。
     * <p>固定真实业务场景下的完整输出文本：2 空格缩进、" : " 键值分隔符、嵌套对象
     * 逐层缩进、对象数组 "[ {" / "} ]" 环绕。期望值为 Jackson 3.2.2 实测输出。</p>
     */
    @Test
    void jsonPrettyFormatTypicalApiResponseExactFormat() {
        logCase("典型API响应精确格式化",
                "固定真实业务场景完整输出：2 空格缩进、\" : \" 键值分隔符、嵌套对象与对象数组的层级缩进及环绕格式");
        String input = "{\"code\":0,\"message\":\"成功\",\"data\":{\"list\":[{\"id\":11,\"name\":\"Alice\"}],\"total\":1}}";
        logInput(input);
        String expected = """
                {
                  "code" : 0,
                  "message" : "成功",
                  "data" : {
                    "list" : [ {
                      "id" : 11,
                      "name" : "Alice"
                    } ],
                    "total" : 1
                  }
                }""";
        String actual = SerializationUtil.jsonPrettyFormat(input);
        assertEquals(expected, normalizeLineEnds(actual));
        logPass("实际输出与期望文本块完全一致（行尾 \\r\\n 规范化为 \\n 后比对）");
    }

    /**
     * 用例：最小对象的两个核心格式要素。
     * <p>用最简单的双字段对象隔离验证「2 空格缩进」与「" : " 键值分隔符」，
     * 排除嵌套结构干扰，便于格式回归时快速定位是哪个要素变化。</p>
     */
    @Test
    void jsonPrettyFormatSimpleObjectTwoSpaceIndentAndKeyColonSeparator() {
        logCase("简单对象基础格式",
                "最小对象隔离验证两大核心要素：2 空格缩进 + \" : \" 键值分隔符");
        String input = "{\"a\":1,\"b\":\"x\"}";
        logInput(input);
        String expected = """
                {
                  "a" : 1,
                  "b" : "x"
                }""";
        String actual = SerializationUtil.jsonPrettyFormat(input);
        assertEquals(expected, normalizeLineEnds(actual));
        logPass("缩进为 2 空格、键值以 \" : \" 分隔，与期望一致");
    }

    /**
     * 用例：数组元素的特殊环绕格式。
     * <p>固定 DefaultPrettyPrinter 的数组排版：对象元素以 "[ {" 开始、"{" 后接
     * ", {" 连接、"} ]" 结束；数值数组折叠为单行 "[ 1, 2, 3 ]"。</p>
     */
    @Test
    void jsonPrettyFormatNestedArraySpacing() {
        logCase("数组元素环绕格式",
                "对象数组以 \" [ {\" 开始 \", {\" 连接 \"} ]\" 结束；数值数组折叠单行 \"[ 1, 2, 3 ]\"");
        String input = "{\"rows\":[{\"v\":1},{\"v\":2}],\"nums\":[1,2,3]}";
        logInput(input);
        String expected = """
                {
                  "rows" : [ {
                    "v" : 1
                  }, {
                    "v" : 2
                  } ],
                  "nums" : [ 1, 2, 3 ]
                }""";
        String actual = SerializationUtil.jsonPrettyFormat(input);
        assertEquals(expected, normalizeLineEnds(actual));
        logPass("数组环绕与折叠格式与期望一致");
    }

    /**
     * 用例：空对象的输出形式。
     * <p>固定边界行为："{ }"（花括号之间恰好一个空格），而非 "{}" 或
     * 多行展开——升级 Jackson 版本时此处最容易悄然变化。</p>
     */
    @Test
    void jsonPrettyFormatEmptyObjectOutputsBraceSpaceBrace() {
        logCase("空对象输出格式", "\"{}\" 应输出 \"{ }\"（花括号间恰一个空格），而非 \"{}\" 或多行展开");
        String actual = SerializationUtil.jsonPrettyFormat("{}");
        assertEquals("{ }", actual);
        logPass("实际输出: [" + actual + "]");
    }

    /**
     * 用例：空数组的输出形式。
     * <p>固定边界行为："[ ]"（方括号之间恰好一个空格），与空对象 "{ }" 规则对称。</p>
     */
    @Test
    void jsonPrettyFormatEmptyArrayOutputsBracketSpaceBracket() {
        logCase("空数组输出格式", "\"[]\" 应输出 \"[ ]\"（方括号间恰一个空格），与空对象规则对称");
        String actual = SerializationUtil.jsonPrettyFormat("[]");
        assertEquals("[ ]", actual);
        logPass("实际输出: [" + actual + "]");
    }

    /**
     * 用例：四种标量的透传行为。
     * <p>数字、字符串、布尔、null 四种标量输入均原样输出、不被包装或改写；
     * 保证方法对非对象/数组类型的 API 响应体同样安全可用。</p>
     */
    @Test
    void jsonPrettyFormatScalarPassThrough() {
        logCase("标量原样透传",
                "数字/字符串/布尔/null 四种标量均原样输出、不被包装或改写");
        logInput("123（数字）");
        assertEquals("123", SerializationUtil.jsonPrettyFormat("123"));
        logInput("\"str\"（字符串）");
        assertEquals("\"str\"", SerializationUtil.jsonPrettyFormat("\"str\""));
        logInput("true（布尔）");
        assertEquals("true", SerializationUtil.jsonPrettyFormat("true"));
        logInput("null（空值）");
        assertEquals("null", SerializationUtil.jsonPrettyFormat("null"));
        logPass("四种标量全部原样透传");
    }

    /**
     * 用例：非 ASCII 字符不转义。
     * <p>中文字符串按原文输出（非 \\uXXXX Unicode 转义），符合日志排查时的
     * 人眼可读诉求——这是本方法的主要使用场景。</p>
     */
    @Test
    void jsonPrettyFormatChineseNotEscaped() {
        logCase("中文不转义", "中文字符串按原文输出，而非 \\uXXXX 转义序列，保证日志人眼可读");
        String input = "{\"message\":\"中文内容\"}";
        logInput(input);
        String expected = """
                {
                  "message" : "中文内容"
                }""";
        String actual = SerializationUtil.jsonPrettyFormat(input);
        assertEquals(expected, normalizeLineEnds(actual));
        assertFalse(actual.contains("\\u"), "不应出现 Unicode 转义序列");
        logPass("中文原样输出且不含 \\uXXXX 转义");
    }

    // ------------------------------------------------------------------
    // 性质契约
    // ------------------------------------------------------------------

    /**
     * 用例：幂等性。
     * <p>对已格式化的输出再次格式化，结果应保持不变——调用方重复处理同一段
     * 文本不会引入二次变形。</p>
     */
    @Test
    void jsonPrettyFormatIdempotent() {
        logCase("幂等性", "对已格式化的输出再次格式化结果不变（第二次调用的打印即为证明）");
        String input = "{\"a\":1,\"b\":{\"c\":[1,2]},\"d\":[{\"e\":\"f\"}]}";
        logInput(input);
        String once = SerializationUtil.jsonPrettyFormat(input);
        String twice = SerializationUtil.jsonPrettyFormat(once);
        assertEquals(once, twice, "对已格式化输入再次格式化应原样返回");
        logPass("首次输出与二次格式化输出完全相等");
    }

    /**
     * 用例：语义等价性。
     * <p>格式化只允许改变空白布局，不允许丢失/改写任何数据：将输入与输出
     * 分别重新解析为 JsonNode 后必须完全相等。</p>
     */
    @Test
    void jsonPrettyFormatPreservesJsonSemantics() {
        logCase("语义等价性", "格式化前后分别重新解析为 JsonNode 必须完全相等——只允许改变空白，不允许改动数据");
        String input = "{\"code\":0,\"data\":{\"list\":[{\"id\":11,\"name\":\"Alice\"}]},\"ok\":true}";
        logInput(input);
        String pretty = SerializationUtil.jsonPrettyFormat(input);
        assertEquals(plainMapper.readTree(input), plainMapper.readTree(pretty),
                "格式化前后 JSON 语义应完全等价");
        logPass("输入与输出重新解析后的 JsonNode 相等");
    }

    /**
     * 用例：行分隔符跟随平台。
     * <p>Jackson 3 DefaultIndenter SYSTEM_LINEFEED 特性行分隔符取系统行尾
     * （Windows \r\n / Linux \n）；本用例锁定「与 System.lineSeparator() 一致」这一行为，
     * 其余用例则规范化后比对以保证跨平台稳定。</p>
     */
    @Test
    void jsonPrettyFormatLineSeparatorFollowsPlatform() {
        logCase("行分隔符跟随平台",
                "行分隔符与 System.lineSeparator() 一致（Jackson 3 SYSTEM_LINEFEED 特性）：Windows \\r\\n、Linux \\n");
        String pretty = SerializationUtil.jsonPrettyFormat("{\"a\":1}");
        assertTrue(pretty.contains("\n"), "应包含换行分隔符");
        if ("\r\n".equals(System.lineSeparator())) {
            assertTrue(pretty.contains("\r\n"), "Windows 平台行分隔符应为 \\r\\n");
            logPass("当前平台 Windows：输出包含 \\r\\n");
        } else {
            assertFalse(pretty.contains("\r"), "非 Windows 平台不应出现 \\r");
            logPass("当前平台非 Windows：输出不含 \\r，仅 \\n");
        }
    }

    // ------------------------------------------------------------------
    // 异常与边界契约
    // ------------------------------------------------------------------

    /**
     * 用例：非法 JSON 的异常契约。
     * <p>三类典型非法输入（语法残缺、尾逗号、非 JSON 文本）均抛非受检的
     * StreamReadException，与 fastjson2 版本的 JSONException 行为等价，
     * 调用方无需新增受检异常处理。</p>
     */
    @Test
    void jsonPrettyFormatInvalidJsonThrowsStreamReadException() {
        logCase("非法JSON抛异常",
                "语法残缺/尾逗号/非JSON文本 三类非法输入均抛 StreamReadException（非受检）");
        for (String bad : List.of("{invalid", "{\"a\":1,}", "not-json")) {
            logInput(bad);
            Exception e = assertThrows(StreamReadException.class,
                    () -> SerializationUtil.jsonPrettyFormat(bad));
            System.out.println("  捕获  : " + e.getClass().getName());
        }
        logPass("三类非法输入均命中 StreamReadException，无半截输出");
    }

    /**
     * 用例：null 入参的异常契约。
     * <p>null 不属于合法 JSON，应在入口处即抛 IllegalArgumentException
     * （Jackson 3 参数校验），消息指明 content 参数为空。</p>
     */
    @Test
    void jsonPrettyFormatNullInputThrowsIllegalArgumentException() {
        logCase("null入参抛异常", "null 入参在解析前即抛 IllegalArgumentException（参数校验）");
        Exception e = assertThrows(IllegalArgumentException.class,
                () -> SerializationUtil.jsonPrettyFormat(null));
        System.out.println("  捕获  : " + e.getClass().getName() + " : " + e.getMessage());
        logPass("null 入参被参数校验拦截，未进入解析流程");
    }

    /**
     * 用例：空/空白输入的 MissingNode 语义。
     * <p>Jackson 3 readTree 对空串与纯空白返回 MissingNode，序列化为字面量
     * "null" 且不抛异常——区别于 null 入参的立即报错，这是升级 Jackson 后
     * 最容易被误判为 bug 的行为，显式固定以免误修。</p>
     */
    @Test
    void jsonPrettyFormatBlankInputOutputsNullLiteral() {
        logCase("空白输入MissingNode语义",
                "空串/纯空白不抛异常：readTree 返回 MissingNode，序列化为字面量 \"null\"（区别于 null 入参的立即报错）");
        logInput("\"\"（空串）");
        assertEquals("null", SerializationUtil.jsonPrettyFormat(""));
        logInput("\"   \"（纯空白）");
        assertEquals("null", SerializationUtil.jsonPrettyFormat("   "));
        logPass("空串与纯空白均输出字面量 \"null\"");
    }

    /**
     * 用例：有效输入的正向冒烟。
     * <p>有效 JSON 输入必返回非 null 的格式化字符串，守住「返回值可用」
     * 这一方法签名承诺（void 升级为 String 后的基础保障）。</p>
     */
    @Test
    void jsonPrettyFormatReturnsNonNullForValidInput() {
        logCase("有效输入返回非null", "冒烟：有效 JSON 必返回非 null 的格式化字符串（void → String 返回值契约的基础保障）");
        String actual = SerializationUtil.jsonPrettyFormat("{\"k\":\"v\"}");
        assertNotNull(actual);
        logPass("返回非 null 字符串，长度=" + actual.length());
    }

    // ------------------------------------------------------------------
    // 断言辅助
    // ------------------------------------------------------------------

    /**
     * 统一行尾为 \n（Jackson 3 行分隔符跟随平台，Windows 为 \r\n），保证期望值跨平台稳定
     */
    private static String normalizeLineEnds(String json) {
        return json.replace("\r\n", "\n");
    }

    /**
     * 打印用例标题与测试点说明（用例输出的第一行块）
     */
    private static void logCase(String name, String point) {
        System.out.println();
        System.out.println("========== [" + name + "] ==========");
        System.out.println("  测试点: " + point);
    }

    /**
     * 打印用例输入（实际输出的 pretty JSON 由 jsonPrettyFormat 方法内部紧随打印）
     */
    private static void logInput(String input) {
        System.out.println("  输入  : " + input);
    }

    /**
     * 打印断言结论（用例输出的收尾行）
     */
    private static void logPass(String conclusion) {
        System.out.println("  [PASS] " + conclusion);
    }
}
