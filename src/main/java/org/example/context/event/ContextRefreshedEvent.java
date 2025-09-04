package org.example.context.event;


import org.example.context.ApplicationContext;
import org.example.context.ApplicationEvent;

/**
 * 上下文刷新事件
 * 当ApplicationContext被初始化或刷新时发布
 */
public class ContextRefreshedEvent extends ApplicationEvent {

    /**
     * 构造函数
     * @param source 事件源（应用上下文）
     */
    public ContextRefreshedEvent(ApplicationContext source) {
        super(source);
    }

    /**
     * 获取应用上下文
     * @return 应用上下文
     */
    public ApplicationContext getApplicationContext() {
        return (ApplicationContext) getSource();
    }
}
