package lab.io.rush.config;

import java.util.HashMap;
import java.util.Map;

import javax.jdo.JDOHelper;
import javax.jdo.PersistenceManagerFactory;
import javax.sql.DataSource;

import org.datanucleus.api.jdo.JDOPersistenceManagerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;

/**
 * Spring FactoryBean 创建 DataNucleus PersistenceManagerFactory，
 * 并传入 datanucleus.schema.autoCreateTables=true 以自动建表。
 */
public class DataNucleusPersistenceManagerFactoryBean implements FactoryBean<PersistenceManagerFactory>, InitializingBean, DisposableBean {

    private DataSource dataSource;
    private PersistenceManagerFactory persistenceManagerFactory;

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void afterPropertiesSet() {
        Map<String, Object> props = new HashMap<>();
        props.put("datanucleus.ConnectionFactory", dataSource);
        props.put("datanucleus.schema.autoCreateTables", "true");
        props.put("datanucleus.NontransactionalRead", "true");
        persistenceManagerFactory = JDOHelper.getPersistenceManagerFactory(props);
    }

    @Override
    public PersistenceManagerFactory getObject() {
        return persistenceManagerFactory;
    }

    @Override
    public Class<?> getObjectType() {
        return PersistenceManagerFactory.class;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }

    @Override
    public void destroy() {
        if (persistenceManagerFactory instanceof JDOPersistenceManagerFactory) {
            ((JDOPersistenceManagerFactory) persistenceManagerFactory).close();
        }
    }
}
