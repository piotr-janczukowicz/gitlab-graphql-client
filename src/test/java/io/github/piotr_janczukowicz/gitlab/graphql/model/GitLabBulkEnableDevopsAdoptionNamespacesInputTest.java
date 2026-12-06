package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkEnableDevopsAdoptionNamespacesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdsIsNull() {
        final GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder builder =
                GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder.builder(
                                ModelCatalogFixtures.bulkEnableDevopsAdoptionNamespacesInput())
                        .namespaceIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBulkEnableDevopsAdoptionNamespacesInput input =
                GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder.builder()
                        .namespaceIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespaceIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBulkEnableDevopsAdoptionNamespacesInput input =
                GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder.builder()
                        .clientMutationId("x")
                        .namespaceIds(List.of("x"))
                        .displayNamespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespaceIds", List.of("x")),
                        entry("displayNamespaceId", "x"));
    }
}
