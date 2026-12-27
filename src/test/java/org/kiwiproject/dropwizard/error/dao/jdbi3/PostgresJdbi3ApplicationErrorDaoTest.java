package org.kiwiproject.dropwizard.error.dao.jdbi3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.kiwiproject.test.junit.jupiter.Jdbi3DaoExtension;
import org.kiwiproject.test.junit.jupiter.PostgresLiquibaseTestcontainersExtension;
import org.testcontainers.junit.jupiter.Testcontainers;

@DisplayName("Jdbi3ApplicationErrorDao (Postgres)")
@Testcontainers(disabledWithoutDocker = true)
class PostgresJdbi3ApplicationErrorDaoTest extends AbstractJdbi3ApplicationErrorDaoTest {

    @RegisterExtension
    static final PostgresLiquibaseTestcontainersExtension POSTGRES =
            PostgresLiquibaseTestcontainersExtension.builder()
                    .changelogPath("dropwizard-app-errors-migrations.xml")
                    .build();

    @RegisterExtension final Jdbi3DaoExtension<Jdbi3ApplicationErrorDao> jdbi3DaoExtension =
            Jdbi3DaoExtension.<Jdbi3ApplicationErrorDao>builder()
                    .daoType(Jdbi3ApplicationErrorDao.class)
                    .dataSource(POSTGRES.getTestDataSource())
                    .plugin(new UtcZonedDateTimeJdbiPlugin())
                    .build();

    @Override
    Jdbi3DaoExtension<Jdbi3ApplicationErrorDao> getTestExtension() {
        return jdbi3DaoExtension;
    }
}
