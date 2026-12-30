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
class GitLabGovernPolicyUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPolicyIdIsNull() {
        final GitLabGovernPolicyUpdateInputBuilder builder = GitLabGovernPolicyUpdateInputBuilder.builder(
                        ModelCatalogFixtures.governPolicyUpdateInput())
                .policyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGovernPolicyUpdateInput input =
                GitLabGovernPolicyUpdateInputBuilder.builder().policyId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("policyId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGovernPolicyUpdateInput input = GitLabGovernPolicyUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .actions(List.of(GitLabJson.of("text")))
                .policyScope(GitLabJson.of("text"))
                .scopeRego("x")
                .mode("x")
                .lifecycleState("x")
                .organizationId("x")
                .groupPath("x")
                .policyId("x")
                .name("x")
                .triggerType("x")
                .rules(List.of(GitLabJson.of("text")))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("actions", List.of(GitLabJson.of("text"))),
                        entry("policyScope", GitLabJson.of("text")),
                        entry("scopeRego", "x"),
                        entry("mode", "x"),
                        entry("lifecycleState", "x"),
                        entry("organizationId", "x"),
                        entry("groupPath", "x"),
                        entry("policyId", "x"),
                        entry("name", "x"),
                        entry("triggerType", "x"),
                        entry("rules", List.of(GitLabJson.of("text"))));
    }
}
