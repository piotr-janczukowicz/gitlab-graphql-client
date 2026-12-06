package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabOrganizationCreateInputBuilder builder = GitLabOrganizationCreateInputBuilder.builder(
                        ModelCatalogFixtures.organizationCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitLabOrganizationCreateInputBuilder builder = GitLabOrganizationCreateInputBuilder.builder(
                        ModelCatalogFixtures.organizationCreateInput())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationCreateInput input = GitLabOrganizationCreateInputBuilder.builder()
                .name("x")
                .path("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("path", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationCreateInput input = GitLabOrganizationCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .avatar(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .name("x")
                .path("x")
                .visibility(GitLabOrganizationVisibility.PRIVATE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("avatar", Upload.of("a.txt", "text/plain", new byte[] {1})),
                        entry("name", "x"),
                        entry("path", "x"),
                        entry("visibility", "private"));
    }
}
