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
class GitLabOrganizationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabOrganizationUpdateInputBuilder builder = GitLabOrganizationUpdateInputBuilder.builder(
                        ModelCatalogFixtures.organizationUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationUpdateInput input =
                GitLabOrganizationUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationUpdateInput input = GitLabOrganizationUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .avatar(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .id("x")
                .name("x")
                .path("x")
                .visibility(GitLabOrganizationVisibility.PRIVATE)
                .policyStoreExperimentEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("avatar", Upload.of("a.txt", "text/plain", new byte[] {1})),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("path", "x"),
                        entry("visibility", "private"),
                        entry("policyStoreExperimentEnabled", true));
    }
}
