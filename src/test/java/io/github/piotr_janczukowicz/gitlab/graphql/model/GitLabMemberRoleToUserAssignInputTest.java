package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMemberRoleToUserAssignInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitLabMemberRoleToUserAssignInputBuilder builder = GitLabMemberRoleToUserAssignInputBuilder.builder(
                        ModelCatalogFixtures.memberRoleToUserAssignInput())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMemberRoleToUserAssignInput input =
                GitLabMemberRoleToUserAssignInputBuilder.builder().userId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMemberRoleToUserAssignInput input = GitLabMemberRoleToUserAssignInputBuilder.builder()
                .clientMutationId("x")
                .userId("x")
                .memberRoleId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("userId", "x"), entry("memberRoleId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenMemberRoleIdIsExplicitlyNull() {
        final GitLabMemberRoleToUserAssignInput input = GitLabMemberRoleToUserAssignInputBuilder.builder()
                .userId("x")
                .memberRoleId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("memberRoleId", null);
    }
}
