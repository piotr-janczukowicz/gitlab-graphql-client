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
class GitLabAiSummarizeNewMergeRequestInputTest {

    private static GitLabAiSummarizeNewMergeRequestInputBuilder valid() {
        return GitLabAiSummarizeNewMergeRequestInputBuilder.builder(
                ModelCatalogFixtures.aiSummarizeNewMergeRequestInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("resourceId", valid().resourceId(null)),
                Arguments.of("sourceBranch", valid().sourceBranch(null)),
                Arguments.of("targetBranch", valid().targetBranch(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiSummarizeNewMergeRequestInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiSummarizeNewMergeRequestInput input = GitLabAiSummarizeNewMergeRequestInputBuilder.builder()
                .resourceId("x")
                .sourceBranch("x")
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("resourceId", "x"), entry("sourceBranch", "x"), entry("targetBranch", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiSummarizeNewMergeRequestInput input = GitLabAiSummarizeNewMergeRequestInputBuilder.builder()
                .resourceId("x")
                .sourceProjectId("x")
                .sourceBranch("x")
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("resourceId", "x"),
                        entry("sourceProjectId", "x"),
                        entry("sourceBranch", "x"),
                        entry("targetBranch", "x"));
    }
}
