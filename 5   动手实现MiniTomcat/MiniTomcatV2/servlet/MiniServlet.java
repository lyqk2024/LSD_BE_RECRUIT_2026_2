/**
 * 自定义接口类（仿照 Servlet 接口）：定义最小 servlet 契约
 */
public interface MiniServlet {

    /**
     * 处理一次请求
     *
     * @param req 请求对象
     * @param resp 响应对象
     */
    void service(MiniRequestV2 req, MiniResponseV2 resp) throws Exception;
}