package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetPreReceiveSecretDetectionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabSetPreReceiveSecretDetectionInputBuilder builder =
                GitLabSetPreReceiveSecretDetectionInputBuilder.builder(
                                ModelCatalogFixtures.setPreReceiveSecretDetectionInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnableIsNull() {
        final GitLabSetPreReceiveSecretDetectionInputBuilder builder =
                GitLabSetPreReceiveSecretDetectionInputBuilder.builder(
                                ModelCatalogFixtures.setPreReceiveSecretDetectionInput())
                        .enable(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enable");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetPreReceiveSecretDetectionInput input = GitLabSetPreReceiveSecretDetectionInputBuilder.builder()
                .namespacePath("x")
                .enable(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("enable", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetPreReceiveSecretDetectionInput input = GitLabSetPreReceiveSecretDetectionInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .enable(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("namespacePath", "x"), entry("enable", true));
    }
}
