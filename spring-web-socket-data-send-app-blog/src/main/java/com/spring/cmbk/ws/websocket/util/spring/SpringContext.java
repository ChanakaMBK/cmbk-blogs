package com.spring.cmbk.ws.websocket.util.spring;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 @author ChanakaKarunarathna
*/

@Component
public class SpringContext implements ApplicationContextAware {

    /** The application context. */
    private static ApplicationContext applicationContext;

    /**
     * Sets the application context.
     *
     * @param applicationContext the application context to set
     * @throws BeansException the beans exception
     */
    @Override
    public synchronized void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        SpringContext.applicationContext = applicationContext;
    }

    /**
     * Get bean.
     *
     * @param beanClass the bean class
     * @return the bean object
     */
    public static <T> T getBean(Class<T> beanClass) {
        return applicationContext.getBean(beanClass);
    }
}