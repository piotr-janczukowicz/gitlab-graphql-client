package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateComplianceRequirementsControlInputTest {

    @Test
    void constructor_shouldRefuseNull_whenComplianceRequirementIdIsNull() {
        final GitLabCreateComplianceRequirementsControlInputBuilder builder =
                GitLabCreateComplianceRequirementsControlInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceRequirementsControlInput())
                        .complianceRequirementId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("complianceRequirementId");
    }

    @Test
    void constructor_shouldRefuseNull_whenParamsIsNull() {
        final GitLabCreateComplianceRequirementsControlInputBuilder builder =
                GitLabCreateComplianceRequirementsControlInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceRequirementsControlInput())
                        .params(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("params");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateComplianceRequirementsControlInput input =
                GitLabCreateComplianceRequirementsControlInputBuilder.builder()
                        .complianceRequirementId("x")
                        .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                                .name("x")
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("complianceRequirementId", "x"), entry("params", Map.ofEntries(entry("name", "x"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateComplianceRequirementsControlInput input =
                GitLabCreateComplianceRequirementsControlInputBuilder.builder()
                        .clientMutationId("x")
                        .complianceRequirementId("x")
                        .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                                .name("x")
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("complianceRequirementId", "x"),
                        entry("params", Map.ofEntries(entry("name", "x"))));
    }
}
