/**
 * 自定义抽象类（仿照 HttpServlet 类）：
 * 提供默认 service 方法实现，并根据请求方法分派到 doGet/doPost
 */
public abstract class MiniHttpServlet implements MiniServlet {

    /**
     * 统一入口：按 method 分派到 doGet/doPost。
     */
    @Override
    public void service(MiniRequestV2 req, MiniResponseV2 resp) throws Exception {
        // TODO
    }

    /**
     * 处理 GET 请求（子类覆盖实现）
     */
    public abstract void doGet(MiniRequestV2 req, MiniResponseV2 resp);

    /**
     * 处理 POST 请求（子类覆盖实现；本题可不支持）。
     */

    public abstract void doPost(MiniRequestV2 req, MiniResponseV2 resp);
}