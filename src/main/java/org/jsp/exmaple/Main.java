package org.jsp.exmaple;

import org.jsp.exmaple.entity.Person;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main
{
    public static void main(String[] args)
    {
        BeanFactory beanFactory =
                new ClassPathXmlApplicationContext("myConfig.xml");

        Person p = (Person) beanFactory.getBean("myPerson");
        System.out.println(p);
    }
}