package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationUserUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabOrganizationUserUpdateInputBuilder builder = GitLabOrganizationUserUpdateInputBuilder.builder(
                        ModelCatalogFixtures.organizationUserUpdateInput())
                .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabOrganizationUserUpdateInputBuilder builder = GitLabOrganizationUserUpdateInputBuilder.builder(
                        ModelCatalogFixtures.organizationUserUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationUserUpdateInput input = GitLabOrganizationUserUpdateInputBuilder.builder()
                .accessLevel(GitLabOrganizationUserAccessLevel.DEFAULT)
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("accessLevel", "DEFAULT"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationUserUpdateInput input = GitLabOrganizationUserUpdateInputBuilder.builder()
                .clientMutationId("x")
                .accessLevel(GitLabOrganizationUserAccessLevel.DEFAULT)
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("accessLevel", "DEFAULT"), entry("id", "x"));
    }
}
