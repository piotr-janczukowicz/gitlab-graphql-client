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
class GitLabVulnerabilitiesDismissInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilityIdsIsNull() {
        final GitLabVulnerabilitiesDismissInputBuilder builder = GitLabVulnerabilitiesDismissInputBuilder.builder(
                        ModelCatalogFixtures.vulnerabilitiesDismissInput())
                .vulnerabilityIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilityIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVulnerabilitiesDismissInput input = GitLabVulnerabilitiesDismissInputBuilder.builder()
                .vulnerabilityIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("vulnerabilityIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVulnerabilitiesDismissInput input = GitLabVulnerabilitiesDismissInputBuilder.builder()
                .clientMutationId("x")
                .vulnerabilityIds(List.of("x"))
                .comment("x")
                .dismissalReason(GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("vulnerabilityIds", List.of("x")),
                        entry("comment", "x"),
                        entry("dismissalReason", "ACCEPTABLE_RISK"));
    }
}
