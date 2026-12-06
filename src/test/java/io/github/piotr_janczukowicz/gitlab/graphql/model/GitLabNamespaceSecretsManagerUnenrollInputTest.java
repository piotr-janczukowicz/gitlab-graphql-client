package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceSecretsManagerUnenrollInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabNamespaceSecretsManagerUnenrollInputBuilder builder =
                GitLabNamespaceSecretsManagerUnenrollInputBuilder.builder(
                                ModelCatalogFixtures.namespaceSecretsManagerUnenrollInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNamespaceSecretsManagerUnenrollInput input =
                GitLabNamespaceSecretsManagerUnenrollInputBuilder.builder()
                        .namespacePath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNamespaceSecretsManagerUnenrollInput input =
                GitLabNamespaceSecretsManagerUnenrollInputBuilder.builder()
                        .clientMutationId("x")
                        .namespacePath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("namespacePath", "x"));
    }
}
