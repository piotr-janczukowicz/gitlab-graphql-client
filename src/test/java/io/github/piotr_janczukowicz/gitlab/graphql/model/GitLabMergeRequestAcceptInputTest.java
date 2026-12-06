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
class GitLabMergeRequestAcceptInputTest {

    private static GitLabMergeRequestAcceptInputBuilder valid() {
        return GitLabMergeRequestAcceptInputBuilder.builder(ModelCatalogFixtures.mergeRequestAcceptInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("sha", valid().sha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMergeRequestAcceptInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestAcceptInput input = GitLabMergeRequestAcceptInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .sha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"), entry("sha", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestAcceptInput input = GitLabMergeRequestAcceptInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .strategy(GitLabMergeStrategyEnum.MERGE_TRAIN)
                .commitMessage("x")
                .sha("x")
                .squashCommitMessage("x")
                .shouldRemoveSourceBranch(true)
                .squash(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("strategy", "MERGE_TRAIN"),
                        entry("commitMessage", "x"),
                        entry("sha", "x"),
                        entry("squashCommitMessage", "x"),
                        entry("shouldRemoveSourceBranch", true),
                        entry("squash", true));
    }
}
