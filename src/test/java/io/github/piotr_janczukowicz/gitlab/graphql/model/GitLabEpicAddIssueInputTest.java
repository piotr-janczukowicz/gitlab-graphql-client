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
class GitLabEpicAddIssueInputTest {

    private static GitLabEpicAddIssueInputBuilder valid() {
        return GitLabEpicAddIssueInputBuilder.builder(ModelCatalogFixtures.epicAddIssueInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("issueIid", valid().issueIid(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabEpicAddIssueInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicAddIssueInput input = GitLabEpicAddIssueInputBuilder.builder()
                .iid("x")
                .groupPath("x")
                .projectPath("x")
                .issueIid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("iid", "x"), entry("groupPath", "x"), entry("projectPath", "x"), entry("issueIid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicAddIssueInput input = GitLabEpicAddIssueInputBuilder.builder()
                .clientMutationId("x")
                .iid("x")
                .groupPath("x")
                .projectPath("x")
                .issueIid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("iid", "x"),
                        entry("groupPath", "x"),
                        entry("projectPath", "x"),
                        entry("issueIid", "x"));
    }
}
