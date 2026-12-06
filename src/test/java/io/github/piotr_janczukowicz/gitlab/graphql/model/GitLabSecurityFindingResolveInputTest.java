package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingResolveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabSecurityFindingResolveInputBuilder builder = GitLabSecurityFindingResolveInputBuilder.builder(
                        ModelCatalogFixtures.securityFindingResolveInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingResolveInputBuilder builder = GitLabSecurityFindingResolveInputBuilder.builder(
                        ModelCatalogFixtures.securityFindingResolveInput())
                .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingResolveInput input = GitLabSecurityFindingResolveInputBuilder.builder()
                .projectPath("x")
                .uuid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("uuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingResolveInput input = GitLabSecurityFindingResolveInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .uuid("x")
                .comment("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("uuid", "x"),
                        entry("comment", "x"));
    }
}
