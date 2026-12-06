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
class GitLabMergeRequestSetReviewersInputTest {

    private static GitLabMergeRequestSetReviewersInputBuilder valid() {
        return GitLabMergeRequestSetReviewersInputBuilder.builder(ModelCatalogFixtures.mergeRequestSetReviewersInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("reviewerUsernames", valid().reviewerUsernames(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMergeRequestSetReviewersInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestSetReviewersInput input = GitLabMergeRequestSetReviewersInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .reviewerUsernames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"), entry("iid", "x"), entry("reviewerUsernames", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestSetReviewersInput input = GitLabMergeRequestSetReviewersInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .reviewerUsernames(List.of("x"))
                .operationMode(GitLabMutationOperationMode.REPLACE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("reviewerUsernames", List.of("x")),
                        entry("operationMode", "REPLACE"));
    }
}
