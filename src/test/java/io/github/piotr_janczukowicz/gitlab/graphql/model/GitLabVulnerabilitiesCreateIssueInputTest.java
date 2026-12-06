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
class GitLabVulnerabilitiesCreateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIsNull() {
        final GitLabVulnerabilitiesCreateIssueInputBuilder builder =
                GitLabVulnerabilitiesCreateIssueInputBuilder.builder(
                                ModelCatalogFixtures.vulnerabilitiesCreateIssueInput())
                        .project(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("project");
    }

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilityIdsIsNull() {
        final GitLabVulnerabilitiesCreateIssueInputBuilder builder =
                GitLabVulnerabilitiesCreateIssueInputBuilder.builder(
                                ModelCatalogFixtures.vulnerabilitiesCreateIssueInput())
                        .vulnerabilityIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilityIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVulnerabilitiesCreateIssueInput input = GitLabVulnerabilitiesCreateIssueInputBuilder.builder()
                .project("x")
                .vulnerabilityIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("project", "x"), entry("vulnerabilityIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVulnerabilitiesCreateIssueInput input = GitLabVulnerabilitiesCreateIssueInputBuilder.builder()
                .clientMutationId("x")
                .project("x")
                .vulnerabilityIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("project", "x"), entry("vulnerabilityIds", List.of("x")));
    }
}
