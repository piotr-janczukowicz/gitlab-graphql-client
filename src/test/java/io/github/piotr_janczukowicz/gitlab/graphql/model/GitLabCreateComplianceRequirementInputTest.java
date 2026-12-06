package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateComplianceRequirementInputTest {

    @Test
    void constructor_shouldRefuseNull_whenComplianceFrameworkIdIsNull() {
        final GitLabCreateComplianceRequirementInputBuilder builder =
                GitLabCreateComplianceRequirementInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceRequirementInput())
                        .complianceFrameworkId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("complianceFrameworkId");
    }

    @Test
    void constructor_shouldRefuseNull_whenParamsIsNull() {
        final GitLabCreateComplianceRequirementInputBuilder builder =
                GitLabCreateComplianceRequirementInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceRequirementInput())
                        .params(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("params");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateComplianceRequirementInput input = GitLabCreateComplianceRequirementInputBuilder.builder()
                .complianceFrameworkId("x")
                .params(GitLabComplianceRequirementInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("complianceFrameworkId", "x"), entry("params", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateComplianceRequirementInput input = GitLabCreateComplianceRequirementInputBuilder.builder()
                .clientMutationId("x")
                .complianceFrameworkId("x")
                .params(GitLabComplianceRequirementInputBuilder.builder().build())
                .controls(List.of(GitLabComplianceRequirementsControlInputBuilder.builder()
                        .name("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("complianceFrameworkId", "x"),
                        entry("params", Map.ofEntries()),
                        entry("controls", List.of(Map.ofEntries(entry("name", "x")))));
    }
}
