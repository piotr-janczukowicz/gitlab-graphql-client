package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMemberRoleCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBaseAccessLevelIsNull() {
        final GitLabMemberRoleCreateInputBuilder builder = GitLabMemberRoleCreateInputBuilder.builder(
                        ModelCatalogFixtures.memberRoleCreateInput())
                .baseAccessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseAccessLevel");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMemberRoleCreateInput input = GitLabMemberRoleCreateInputBuilder.builder()
                .baseAccessLevel(GitLabMemberRolesAccessLevel.MINIMAL_ACCESS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("baseAccessLevel", "MINIMAL_ACCESS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMemberRoleCreateInput input = GitLabMemberRoleCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .name("x")
                .permissions(List.of(GitLabMemberRolePermission.APPLY_SECURITY_SCAN_PROFILES))
                .baseAccessLevel(GitLabMemberRolesAccessLevel.MINIMAL_ACCESS)
                .groupPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("permissions", List.of("APPLY_SECURITY_SCAN_PROFILES")),
                        entry("baseAccessLevel", "MINIMAL_ACCESS"),
                        entry("groupPath", "x"));
    }
}
