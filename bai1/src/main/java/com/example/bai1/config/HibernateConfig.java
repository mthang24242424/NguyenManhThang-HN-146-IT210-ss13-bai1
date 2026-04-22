package com.example.bai1.config;

import org.hibernate.SessionFactory;
import org.hibernate.integrator.spi.Integrator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration

public class HibernateConfig {
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactoryBean = new LocalSessionFactoryBean();

        // thông tin kết nối đến Database
        sessionFactoryBean.setDataSource(dataSource);

        // quét các thực thể để khởi tạo đối tượng
        sessionFactoryBean.setPackagesToScan("com.example.bai1.model");

        // cấu hình thông số về hibernate, show sql, format sql, ddl.auto
        Properties properties = new Properties();
        properties.put("hibernata.dialect","org.hibernate.dialect.MySQL8Dialect");
        properties.put("hibernate.show_sql","true");
        properties.put("hibernate.format_sql","true");
        properties.put("hibernate.hbm2ddl.auto","update");

        sessionFactoryBean.setHibernateProperties(properties);

        return sessionFactoryBean;
    }
    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory){
        return new HibernateTransactionManager(sessionFactory);
    }
}
