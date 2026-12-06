package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateComplianceFrameworkInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabCreateComplianceFrameworkInputBuilder builder = GitLabCreateComplianceFrameworkInputBuilder.builder(
                        ModelCatalogFixtures.createComplianceFrameworkInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenParamsIsNull() {
        final GitLabCreateComplianceFrameworkInputBuilder builder = GitLabCreateComplianceFrameworkInputBuilder.builder(
                        ModelCatalogFixtures.createComplianceFrameworkInput())
                .params(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("params");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateComplianceFrameworkInput input = GitLabCreateComplianceFrameworkInputBuilder.builder()
                .namespacePath("x")
                .params(GitLabComplianceFrameworkInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("params", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateComplianceFrameworkInput input = GitLabCreateComplianceFrameworkInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .params(GitLabComplianceFrameworkInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("namespacePath", "x"), entry("params", Map.ofEntries()));
    }
}
