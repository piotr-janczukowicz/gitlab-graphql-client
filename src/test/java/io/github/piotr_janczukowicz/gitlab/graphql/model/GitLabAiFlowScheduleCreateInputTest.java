package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabAiFlowScheduleCreateInputTest {

    private static GitLabAiFlowScheduleCreateInputBuilder valid() {
        return GitLabAiFlowScheduleCreateInputBuilder.builder(ModelCatalogFixtures.aiFlowScheduleCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("flowTriggerId", valid().flowTriggerId(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("cron", valid().cron(null)),
                Arguments.of("cronTimezone", valid().cronTimezone(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiFlowScheduleCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiFlowScheduleCreateInput input = GitLabAiFlowScheduleCreateInputBuilder.builder()
                .flowTriggerId("x")
                .description("x")
                .cron("x")
                .cronTimezone("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("flowTriggerId", "x"),
                        entry("description", "x"),
                        entry("cron", "x"),
                        entry("cronTimezone", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiFlowScheduleCreateInput input = GitLabAiFlowScheduleCreateInputBuilder.builder()
                .clientMutationId("x")
                .flowTriggerId("x")
                .description("x")
                .cron("x")
                .cronTimezone("x")
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("flowTriggerId", "x"),
                        entry("description", "x"),
                        entry("cron", "x"),
                        entry("cronTimezone", "x"),
                        entry("active", true));
    }
}
