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
class GitLabVulnerabilitiesRemoveAllFromProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdsIsNull() {
        final GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder builder =
                GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder.builder(
                                ModelCatalogFixtures.vulnerabilitiesRemoveAllFromProjectInput())
                        .projectIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVulnerabilitiesRemoveAllFromProjectInput input =
                GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder.builder()
                        .projectIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVulnerabilitiesRemoveAllFromProjectInput input =
                GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder.builder()
                        .clientMutationId("x")
                        .projectIds(List.of("x"))
                        .resolvedOnDefaultBranch(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectIds", List.of("x")),
                        entry("resolvedOnDefaultBranch", true));
    }
}
