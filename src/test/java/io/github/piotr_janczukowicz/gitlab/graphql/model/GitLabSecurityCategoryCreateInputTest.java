package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityCategoryCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabSecurityCategoryCreateInputBuilder builder = GitLabSecurityCategoryCreateInputBuilder.builder(
                        ModelCatalogFixtures.securityCategoryCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabSecurityCategoryCreateInputBuilder builder = GitLabSecurityCategoryCreateInputBuilder.builder(
                        ModelCatalogFixtures.securityCategoryCreateInput())
                .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityCategoryCreateInput input = GitLabSecurityCategoryCreateInputBuilder.builder()
                .name("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityCategoryCreateInput input = GitLabSecurityCategoryCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .multipleSelection(true)
                .name("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("multipleSelection", true),
                        entry("name", "x"),
                        entry("namespaceId", "x"));
    }
}
