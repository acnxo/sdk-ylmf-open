package io.github.acnxo.sdk.ylmf.open.util;

import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link SerializationUtil#toJSONString(Object)} 契约测试（OSS 回调载荷视角）
 *
 * <p>该方法自 fastjson2 迁移而来（2026-08-26），是 {@code x-oss-callback-var} 载荷的
 * 序列化入口——HTTP 直传通道（OssHttpUploadServiceImpl 的 CallbackResolver 链路）使用，
 * 保证 Base64 编码前字节一致（TC-L1-04）。本测试固定迁移后的精确输出契约：</p>
 *
 * <ul>
 *   <li>字段名：遵循 {@code @JsonProperty} 自定义映射（"x:bucket" 等 115 协议要求的前缀形式）；</li>
 *   <li>字段顺序：遵循 {@code @JsonPropertyOrder} 声明序（fastjson2 忽略该注解按字母序输出，
 *       为已知差异；JSON 对象语义无序，服务端按键取值不受影响）；</li>
 *   <li>null 字段：显式输出（与 fastjson2 默认行为一致）。</li>
 * </ul>
 *
 * @author CNXNC
 * @since 20260826
 */
class SerializationUtilToJsonStringContractTest {

    /** 构造全字段的合并后 CallbackVar（模拟 CallbackResolver.mergeVar 产物） */
    private static CallbackVar fullCallbackVar() {
        CallbackVar v = new CallbackVar();
        v.setBucket("test-bucket");
        v.setObject("2026/08/file.zip");
        v.setSize("12345");
        v.setSha1("ABCDEF0123456789ABCDEF0123456789ABCDEF01");
        v.setPickCode("pc001");
        v.setUserId("u1001");
        v.setBehaviorType("1");
        v.setSource("src");
        v.setTarget("dst");
        v.setTaskUid("task-0001");
        return v;
    }

    /**
     * 用例：全字段实例的精确序列化输出。
     * <p>固定 115 协议要求的 "x:" 前缀字段名与 @JsonPropertyOrder 声明顺序
     * （bucket → object → size → sha1 → pick_code → user_id → behavior_type →
     * source → target → task_uid），期望值为 Jackson 3 实测输出。</p>
     */
    @Test
    void callbackVarFullFieldsExactOutput() {
        logCase("全字段精确输出",
                "固定 \"x:\" 前缀字段名与 @JsonPropertyOrder 声明顺序的完整紧凑 JSON（callback-var 载荷契约）");
        CallbackVar v = fullCallbackVar();
        String expected = "{\"x:bucket\":\"test-bucket\",\"x:object\":\"2026/08/file.zip\","
                + "\"x:size\":\"12345\",\"x:sha1\":\"ABCDEF0123456789ABCDEF0123456789ABCDEF01\","
                + "\"x:pick_code\":\"pc001\",\"x:user_id\":\"u1001\",\"x:behavior_type\":\"1\","
                + "\"x:source\":\"src\",\"x:target\":\"dst\",\"x:task_uid\":\"task-0001\"}";
        logInput(v.toString());
        String actual = SerializationUtil.toJSONString(v);
        System.out.println("  输出  : " + actual);
        assertEquals(expected, actual);
        logPass("字段名、值与顺序与期望完全一致");
    }

    /**
     * 用例：null 字段显式保留。
     * <p>未赋值字段以 "x:task_uid":null 形式出现在输出中而非被忽略，
     * 与迁移前 fastjson2 默认行为一致。</p>
     */
    @Test
    void callbackVarNullFieldsExplicitlyKept() {
        logCase("null 字段显式保留",
                "仅赋值 bucket/object/sha1/pickCode 四个合并字段，其余六个字段应显式输出 null 而非被省略");
        CallbackVar v = new CallbackVar();
        v.setBucket("bkt");
        v.setObject("obj");
        v.setSize("1");
        v.setSha1("sha1-x");
        String expected = "{\"x:bucket\":\"bkt\",\"x:object\":\"obj\",\"x:size\":\"1\",\"x:sha1\":\"sha1-x\","
                + "\"x:pick_code\":null,\"x:user_id\":null,\"x:behavior_type\":null,"
                + "\"x:source\":null,\"x:target\":null,\"x:task_uid\":null}";
        logInput("仅 4 个合并字段，其余 null");
        String actual = SerializationUtil.toJSONString(v);
        System.out.println("  输出  : " + actual);
        assertEquals(expected, actual);
        assertTrue(actual.contains("\"x:task_uid\":null"), "null 字段应显式输出");
        logPass("null 字段全部显式保留，与 fastjson2 默认行为一致");
    }

    /**
     * 用例：重复调用确定性。
     * <p>同一实例多次序列化结果逐字节相同——SDK 与 HTTP 双通道各自调用本方法
     * 得到相同字节序列，是 TC-L1-04「Base64 值一致」断言成立的根基。</p>
     */
    @Test
    void repeatedCallsDeterministicForDualChannelConsistency() {
        logCase("双通道确定性",
                "同一实例两次序列化逐字节相同——SDK/HTTP 两通道共用本方法时 Base64 必然一致（TC-L1-04 根基）");
        String once = SerializationUtil.toJSONString(fullCallbackVar());
        String twice = SerializationUtil.toJSONString(fullCallbackVar());
        logInput("fullCallbackVar() × 2");
        assertEquals(once, twice, "序列化必须确定性（无随机顺序/时间因素）");
        // 协议视角：输出可被 Base64 无损编码（x-oss-callback-var 头的实际形态）
        String encoded = Base64.getEncoder().encodeToString(once.getBytes(StandardCharsets.UTF_8));
        String decoded = new String(Base64.getDecoder().decode(encoded), StandardCharsets.UTF_8);
        assertEquals(once, decoded, "Base64 编解码往返无损");
        logPass("两次输出相等且 Base64 往返无损");
    }

    // ------------------------------------------------------------------
    // 控制台输出辅助
    // ------------------------------------------------------------------

    /**
     * 打印用例标题与测试点说明
     */
    private static void logCase(String name, String point) {
        System.out.println();
        System.out.println("========== [" + name + "] ==========");
        System.out.println("  测试点: " + point);
    }

    /**
     * 打印用例输入
     */
    private static void logInput(String input) {
        System.out.println("  输入  : " + input);
    }

    /**
     * 打印断言结论
     */
    private static void logPass(String conclusion) {
        System.out.println("  [PASS] " + conclusion);
    }
}
