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
class GitLabCommitCreateInputTest {

    private static GitLabCommitCreateInputBuilder valid() {
        return GitLabCommitCreateInputBuilder.builder(ModelCatalogFixtures.commitCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("branch", valid().branch(null)),
                Arguments.of("message", valid().message(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCommitCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCommitCreateInput input = GitLabCommitCreateInputBuilder.builder()
                .projectPath("x")
                .branch("x")
                .message("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("branch", "x"), entry("message", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCommitCreateInput input = GitLabCommitCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .branch("x")
                .startBranch("x")
                .startSha("x")
                .startProjectPath("x")
                .message("x")
                .actions(List.of(GitLabCommitActionBuilder.builder()
                        .action(GitLabCommitActionMode.CREATE)
                        .filePath("x")
                        .build()))
                .allowEmpty(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("branch", "x"),
                        entry("startBranch", "x"),
                        entry("startSha", "x"),
                        entry("startProjectPath", "x"),
                        entry("message", "x"),
                        entry("actions", List.of(Map.ofEntries(entry("action", "CREATE"), entry("filePath", "x")))),
                        entry("allowEmpty", true));
    }
}
