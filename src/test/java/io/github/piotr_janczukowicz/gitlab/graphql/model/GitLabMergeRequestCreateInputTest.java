package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabMergeRequestCreateInputTest {

    private static GitLabMergeRequestCreateInputBuilder valid() {
        return GitLabMergeRequestCreateInputBuilder.builder(ModelCatalogFixtures.mergeRequestCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("sourceBranch", valid().sourceBranch(null)),
                Arguments.of("targetBranch", valid().targetBranch(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMergeRequestCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestCreateInput input = GitLabMergeRequestCreateInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .sourceBranch("x")
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("title", "x"),
                        entry("sourceBranch", "x"),
                        entry("targetBranch", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestCreateInput input = GitLabMergeRequestCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .title("x")
                .sourceBranch("x")
                .targetBranch("x")
                .description("x")
                .labels(List.of("x"))
                .mergeAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .mergeBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .removeSourceBranch(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("title", "x"),
                        entry("sourceBranch", "x"),
                        entry("targetBranch", "x"),
                        entry("description", "x"),
                        entry("labels", List.of("x")),
                        entry("mergeAfter", "2024-05-01T10:15:30Z"),
                        entry("mergeBefore", "2024-05-01T10:15:30Z"),
                        entry("removeSourceBranch", true));
    }
}
