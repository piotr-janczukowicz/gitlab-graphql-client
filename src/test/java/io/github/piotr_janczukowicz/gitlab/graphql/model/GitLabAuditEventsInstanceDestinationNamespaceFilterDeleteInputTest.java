package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceFilterIdIsNull() {
        final GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder builder =
                GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsInstanceDestinationNamespaceFilterDeleteInput())
                        .namespaceFilterId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceFilterId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput input =
                GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder.builder()
                        .namespaceFilterId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespaceFilterId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput input =
                GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .namespaceFilterId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("namespaceFilterId", "x"));
    }
}
