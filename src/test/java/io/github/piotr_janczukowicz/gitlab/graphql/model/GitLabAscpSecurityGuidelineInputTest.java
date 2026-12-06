package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpSecurityGuidelineInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabAscpSecurityGuidelineInputBuilder builder = GitLabAscpSecurityGuidelineInputBuilder.builder(
                        ModelCatalogFixtures.ascpSecurityGuidelineInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenOperationIsNull() {
        final GitLabAscpSecurityGuidelineInputBuilder builder = GitLabAscpSecurityGuidelineInputBuilder.builder(
                        ModelCatalogFixtures.ascpSecurityGuidelineInput())
                .operation(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operation");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAscpSecurityGuidelineInput input = GitLabAscpSecurityGuidelineInputBuilder.builder()
                .name("x")
                .operation("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("operation", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAscpSecurityGuidelineInput input = GitLabAscpSecurityGuidelineInputBuilder.builder()
                .name("x")
                .operation("x")
                .legitimateUse("x")
                .securityBoundary("x")
                .businessContext("x")
                .severityIfViolated(GitLabAscpSeverity.LOW)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("operation", "x"),
                        entry("legitimateUse", "x"),
                        entry("securityBoundary", "x"),
                        entry("businessContext", "x"),
                        entry("severityIfViolated", "LOW"));
    }
}
