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
class GitLabProjectMemberBulkUpdateInputTest {

    private static GitLabProjectMemberBulkUpdateInputBuilder valid() {
        return GitLabProjectMemberBulkUpdateInputBuilder.builder(ModelCatalogFixtures.projectMemberBulkUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("userIds", valid().userIds(null)),
                Arguments.of("accessLevel", valid().accessLevel(null)),
                Arguments.of("projectId", valid().projectId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectMemberBulkUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectMemberBulkUpdateInput input = GitLabProjectMemberBulkUpdateInputBuilder.builder()
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("userIds", List.of("x")), entry("accessLevel", "GUEST"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectMemberBulkUpdateInput input = GitLabProjectMemberBulkUpdateInputBuilder.builder()
                .clientMutationId("x")
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .expiresAt(Instant.parse("2024-05-01T10:15:30Z"))
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("userIds", List.of("x")),
                        entry("accessLevel", "GUEST"),
                        entry("expiresAt", "2024-05-01T10:15:30Z"),
                        entry("projectId", "x"));
    }
}
