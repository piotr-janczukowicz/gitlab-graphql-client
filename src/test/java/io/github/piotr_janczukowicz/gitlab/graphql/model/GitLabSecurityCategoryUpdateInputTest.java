package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityCategoryUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabSecurityCategoryUpdateInputBuilder builder = GitLabSecurityCategoryUpdateInputBuilder.builder(
                        ModelCatalogFixtures.securityCategoryUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabSecurityCategoryUpdateInputBuilder builder = GitLabSecurityCategoryUpdateInputBuilder.builder(
                        ModelCatalogFixtures.securityCategoryUpdateInput())
                .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityCategoryUpdateInput input = GitLabSecurityCategoryUpdateInputBuilder.builder()
                .id("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityCategoryUpdateInput input = GitLabSecurityCategoryUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .id("x")
                .name("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("namespaceId", "x"));
    }
}
