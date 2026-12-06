package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGovernPolicyCreateInputTest {

    private static GitLabGovernPolicyCreateInputBuilder valid() {
        return GitLabGovernPolicyCreateInputBuilder.builder(ModelCatalogFixtures.governPolicyCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("triggerType", valid().triggerType(null)),
                Arguments.of("rules", valid().rules(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGovernPolicyCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGovernPolicyCreateInput input = GitLabGovernPolicyCreateInputBuilder.builder()
                .name("x")
                .triggerType("x")
                .rules(List.of(GitLabJson.of("text")))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("triggerType", "x"), entry("rules", List.of(GitLabJson.of("text"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGovernPolicyCreateInput input = GitLabGovernPolicyCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .actions(List.of(GitLabJson.of("text")))
                .policyScope(GitLabJson.of("text"))
                .scopeRego("x")
                .mode("x")
                .lifecycleState("x")
                .organizationId("x")
                .groupPath("x")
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
                        entry("name", "x"),
                        entry("triggerType", "x"),
                        entry("rules", List.of(GitLabJson.of("text"))));
    }
}
