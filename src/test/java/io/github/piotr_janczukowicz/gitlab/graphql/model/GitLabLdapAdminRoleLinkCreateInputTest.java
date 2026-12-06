package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLdapAdminRoleLinkCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAdminMemberRoleIdIsNull() {
        final GitLabLdapAdminRoleLinkCreateInputBuilder builder = GitLabLdapAdminRoleLinkCreateInputBuilder.builder(
                        ModelCatalogFixtures.ldapAdminRoleLinkCreateInput())
                .adminMemberRoleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("adminMemberRoleId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProviderIsNull() {
        final GitLabLdapAdminRoleLinkCreateInputBuilder builder = GitLabLdapAdminRoleLinkCreateInputBuilder.builder(
                        ModelCatalogFixtures.ldapAdminRoleLinkCreateInput())
                .provider(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("provider");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLdapAdminRoleLinkCreateInput input = GitLabLdapAdminRoleLinkCreateInputBuilder.builder()
                .adminMemberRoleId("x")
                .provider("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("adminMemberRoleId", "x"), entry("provider", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLdapAdminRoleLinkCreateInput input = GitLabLdapAdminRoleLinkCreateInputBuilder.builder()
                .clientMutationId("x")
                .adminMemberRoleId("x")
                .provider("x")
                .cn("x")
                .filter("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("adminMemberRoleId", "x"),
                        entry("provider", "x"),
                        entry("cn", "x"),
                        entry("filter", "x"));
    }
}
