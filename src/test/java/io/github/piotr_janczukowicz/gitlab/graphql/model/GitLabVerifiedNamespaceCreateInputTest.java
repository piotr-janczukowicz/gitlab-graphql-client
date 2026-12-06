package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVerifiedNamespaceCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabVerifiedNamespaceCreateInputBuilder builder = GitLabVerifiedNamespaceCreateInputBuilder.builder(
                        ModelCatalogFixtures.verifiedNamespaceCreateInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenVerificationLevelIsNull() {
        final GitLabVerifiedNamespaceCreateInputBuilder builder = GitLabVerifiedNamespaceCreateInputBuilder.builder(
                        ModelCatalogFixtures.verifiedNamespaceCreateInput())
                .verificationLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("verificationLevel");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVerifiedNamespaceCreateInput input = GitLabVerifiedNamespaceCreateInputBuilder.builder()
                .namespacePath("x")
                .verificationLevel(GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("namespacePath", "x"), entry("verificationLevel", "GITLAB_MAINTAINED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVerifiedNamespaceCreateInput input = GitLabVerifiedNamespaceCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .verificationLevel(GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("verificationLevel", "GITLAB_MAINTAINED"));
    }
}
