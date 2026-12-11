package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationRetryDuoSessionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder builder =
                GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationRetryDuoSessionInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenSessionIdIsNull() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder builder =
                GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationRetryDuoSessionInput())
                        .sessionId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sessionId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionInput input =
                GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder()
                        .projectPath("x")
                        .sessionId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("sessionId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionInput input =
                GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .sessionId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectPath", "x"), entry("sessionId", "x"));
    }
}
