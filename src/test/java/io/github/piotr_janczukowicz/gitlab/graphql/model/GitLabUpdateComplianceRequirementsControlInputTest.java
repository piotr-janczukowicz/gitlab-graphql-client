package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateComplianceRequirementsControlInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateComplianceRequirementsControlInputBuilder builder =
                GitLabUpdateComplianceRequirementsControlInputBuilder.builder(
                                ModelCatalogFixtures.updateComplianceRequirementsControlInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenParamsIsNull() {
        final GitLabUpdateComplianceRequirementsControlInputBuilder builder =
                GitLabUpdateComplianceRequirementsControlInputBuilder.builder(
                                ModelCatalogFixtures.updateComplianceRequirementsControlInput())
                        .params(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("params");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateComplianceRequirementsControlInput input =
                GitLabUpdateComplianceRequirementsControlInputBuilder.builder()
                        .id("x")
                        .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                                .name("x")
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("params", Map.ofEntries(entry("name", "x"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateComplianceRequirementsControlInput input =
                GitLabUpdateComplianceRequirementsControlInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                                .name("x")
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("params", Map.ofEntries(entry("name", "x"))));
    }
}
