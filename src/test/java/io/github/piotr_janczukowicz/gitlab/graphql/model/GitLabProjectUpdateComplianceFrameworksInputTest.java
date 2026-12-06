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
class GitLabProjectUpdateComplianceFrameworksInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabProjectUpdateComplianceFrameworksInputBuilder builder =
                GitLabProjectUpdateComplianceFrameworksInputBuilder.builder(
                                ModelCatalogFixtures.projectUpdateComplianceFrameworksInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenComplianceFrameworkIdsIsNull() {
        final GitLabProjectUpdateComplianceFrameworksInputBuilder builder =
                GitLabProjectUpdateComplianceFrameworksInputBuilder.builder(
                                ModelCatalogFixtures.projectUpdateComplianceFrameworksInput())
                        .complianceFrameworkIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("complianceFrameworkIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectUpdateComplianceFrameworksInput input =
                GitLabProjectUpdateComplianceFrameworksInputBuilder.builder()
                        .projectId("x")
                        .complianceFrameworkIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"), entry("complianceFrameworkIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectUpdateComplianceFrameworksInput input =
                GitLabProjectUpdateComplianceFrameworksInputBuilder.builder()
                        .clientMutationId("x")
                        .projectId("x")
                        .complianceFrameworkIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("complianceFrameworkIds", List.of("x")));
    }
}
