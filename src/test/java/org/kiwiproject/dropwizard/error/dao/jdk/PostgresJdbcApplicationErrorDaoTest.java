package org.kiwiproject.dropwizard.error.dao.jdk;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.kiwiproject.test.jdbc.SimpleSingleConnectionDataSource;
import org.kiwiproject.test.junit.jupiter.PostgresLiquibaseTestcontainersExtension;
import org.testcontainers.junit.jupiter.Testcontainers;

@DisplayName("JdbcApplicationErrorDao (Postgres)")
@Testcontainers(disabledWithoutDocker = true)
public class PostgresJdbcApplicationErrorDaoTest extends AbstractJdbcApplicationErrorDaoTest {

    @RegisterExtension
    static final PostgresLiquibaseTestcontainersExtension POSTGRES =
            PostgresLiquibaseTestcontainersExtension.builder()
                    .changelogPath("dropwizard-app-errors-migrations.xml")
                    .build();

    @Override
    protected SimpleSingleConnectionDataSource getDataSource() {
        return POSTGRES.getTestDataSource();
    }
}
