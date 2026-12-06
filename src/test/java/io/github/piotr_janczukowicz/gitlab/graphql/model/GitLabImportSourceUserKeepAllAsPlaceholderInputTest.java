package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabImportSourceUserKeepAllAsPlaceholderInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder builder =
                GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder.builder(
                                ModelCatalogFixtures.importSourceUserKeepAllAsPlaceholderInput())
                        .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabImportSourceUserKeepAllAsPlaceholderInput input =
                GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder.builder()
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabImportSourceUserKeepAllAsPlaceholderInput input =
                GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder.builder()
                        .clientMutationId("x")
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("namespaceId", "x"));
    }
}
