package org.example.beans;

/**
 * Bean异常
 * Spring Bean相关异常的基类
 */
public class BeansException extends RuntimeException {

    /**
     * 创建一个新的 Bean 异常
     * @param message 异常消息
     */
    public BeansException(String message) {
        super(message);
    }

    /**
     * 创建一个新的 Bean 异常
     * @param message 异常消息
     * @param cause   原始异常
     */
    public BeansException(String message, Throwable cause) {
        super(message, cause);
    }
}
