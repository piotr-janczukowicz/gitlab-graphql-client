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
class GitLabMemberRoleAdminUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabMemberRoleAdminUpdateInputBuilder builder = GitLabMemberRoleAdminUpdateInputBuilder.builder(
                        ModelCatalogFixtures.memberRoleAdminUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMemberRoleAdminUpdateInput input =
                GitLabMemberRoleAdminUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMemberRoleAdminUpdateInput input = GitLabMemberRoleAdminUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .name("x")
                .permissions(List.of(GitLabMemberRoleAdminPermission.READ_ADMIN_CICD))
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("permissions", List.of("READ_ADMIN_CICD")),
                        entry("id", "x"));
    }
}
