package org.example;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

// Interface Aware Stage - It is also BeenLifeCycle part

@Component("InterfaceAware")
public class InterfacesAwareDemo implements BeanNameAware, ApplicationContextAware {

    // This is auto call by spring without any created object because we are implements BeanNameAware interface.
    @Override
    public void setBeanName(String name) {
        System.out.println("Been Name : " + name);
    }

    // This is auto call by spring without any created object because are implements ApplicationContextAware interface.
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application Context is name : " + applicationContext.getClass());
    }




}
