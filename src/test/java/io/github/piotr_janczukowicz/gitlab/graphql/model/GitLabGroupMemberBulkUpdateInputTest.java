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
class GitLabGroupMemberBulkUpdateInputTest {

    private static GitLabGroupMemberBulkUpdateInputBuilder valid() {
        return GitLabGroupMemberBulkUpdateInputBuilder.builder(ModelCatalogFixtures.groupMemberBulkUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("userIds", valid().userIds(null)),
                Arguments.of("accessLevel", valid().accessLevel(null)),
                Arguments.of("groupId", valid().groupId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGroupMemberBulkUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupMemberBulkUpdateInput input = GitLabGroupMemberBulkUpdateInputBuilder.builder()
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("userIds", List.of("x")), entry("accessLevel", "GUEST"), entry("groupId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupMemberBulkUpdateInput input = GitLabGroupMemberBulkUpdateInputBuilder.builder()
                .clientMutationId("x")
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .expiresAt(Instant.parse("2024-05-01T10:15:30Z"))
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("userIds", List.of("x")),
                        entry("accessLevel", "GUEST"),
                        entry("expiresAt", "2024-05-01T10:15:30Z"),
                        entry("groupId", "x"));
    }
}
