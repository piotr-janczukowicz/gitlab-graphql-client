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
class GitLabEscalationPolicyCreateInputTest {

    private static GitLabEscalationPolicyCreateInputBuilder valid() {
        return GitLabEscalationPolicyCreateInputBuilder.builder(ModelCatalogFixtures.escalationPolicyCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("rules", valid().rules(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabEscalationPolicyCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEscalationPolicyCreateInput input = GitLabEscalationPolicyCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .rules(List.of(GitLabEscalationRuleInputBuilder.builder()
                        .elapsedTimeSeconds(1)
                        .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry(
                                "rules",
                                List.of(Map.ofEntries(
                                        entry("elapsedTimeSeconds", 1), entry("status", "ACKNOWLEDGED")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEscalationPolicyCreateInput input = GitLabEscalationPolicyCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .name("x")
                .description("x")
                .rules(List.of(GitLabEscalationRuleInputBuilder.builder()
                        .elapsedTimeSeconds(1)
                        .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry(
                                "rules",
                                List.of(Map.ofEntries(
                                        entry("elapsedTimeSeconds", 1), entry("status", "ACKNOWLEDGED")))));
    }
}
