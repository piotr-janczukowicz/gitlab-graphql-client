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
class GitLabMemberRoleUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabMemberRoleUpdateInputBuilder builder = GitLabMemberRoleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.memberRoleUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMemberRoleUpdateInput input =
                GitLabMemberRoleUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMemberRoleUpdateInput input = GitLabMemberRoleUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .name("x")
                .permissions(List.of(GitLabMemberRolePermission.APPLY_SECURITY_SCAN_PROFILES))
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("permissions", List.of("APPLY_SECURITY_SCAN_PROFILES")),
                        entry("id", "x"));
    }
}
