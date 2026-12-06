package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDestinationIdIsNull() {
        final GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder builder =
                GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsGroupDestinationNamespaceFilterCreateInput())
                        .destinationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput input =
                GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder.builder()
                        .destinationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("destinationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput input =
                GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .destinationId("x")
                        .namespacePath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("destinationId", "x"), entry("namespacePath", "x"));
    }
}
