package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSetComplianceFrameworkInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabProjectSetComplianceFrameworkInputBuilder builder =
                GitLabProjectSetComplianceFrameworkInputBuilder.builder(
                                ModelCatalogFixtures.projectSetComplianceFrameworkInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSetComplianceFrameworkInput input = GitLabProjectSetComplianceFrameworkInputBuilder.builder()
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSetComplianceFrameworkInput input = GitLabProjectSetComplianceFrameworkInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .complianceFrameworkId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("projectId", "x"), entry("complianceFrameworkId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenComplianceFrameworkIdIsExplicitlyNull() {
        final GitLabProjectSetComplianceFrameworkInput input = GitLabProjectSetComplianceFrameworkInputBuilder.builder()
                .projectId("x")
                .complianceFrameworkId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("complianceFrameworkId", null);
    }
}
