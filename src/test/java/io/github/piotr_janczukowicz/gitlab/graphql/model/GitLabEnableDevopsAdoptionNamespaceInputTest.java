package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnableDevopsAdoptionNamespaceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabEnableDevopsAdoptionNamespaceInputBuilder builder =
                GitLabEnableDevopsAdoptionNamespaceInputBuilder.builder(
                                ModelCatalogFixtures.enableDevopsAdoptionNamespaceInput())
                        .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEnableDevopsAdoptionNamespaceInput input = GitLabEnableDevopsAdoptionNamespaceInputBuilder.builder()
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEnableDevopsAdoptionNamespaceInput input = GitLabEnableDevopsAdoptionNamespaceInputBuilder.builder()
                .clientMutationId("x")
                .namespaceId("x")
                .displayNamespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("namespaceId", "x"), entry("displayNamespaceId", "x"));
    }
}
