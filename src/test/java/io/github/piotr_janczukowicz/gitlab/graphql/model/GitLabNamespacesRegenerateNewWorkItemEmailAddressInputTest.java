package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespacesRegenerateNewWorkItemEmailAddressInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder builder =
                GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder.builder(
                                ModelCatalogFixtures.namespacesRegenerateNewWorkItemEmailAddressInput())
                        .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNamespacesRegenerateNewWorkItemEmailAddressInput input =
                GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder.builder()
                        .fullPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNamespacesRegenerateNewWorkItemEmailAddressInput input =
                GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder.builder()
                        .clientMutationId("x")
                        .fullPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("fullPath", "x"));
    }
}
