package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsStreamingInstanceHeadersDestroyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenHeaderIdIsNull() {
        final GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder builder =
                GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingInstanceHeadersDestroyInput())
                        .headerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headerId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsStreamingInstanceHeadersDestroyInput input =
                GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder.builder()
                        .headerId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("headerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsStreamingInstanceHeadersDestroyInput input =
                GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder.builder()
                        .clientMutationId("x")
                        .headerId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("headerId", "x"));
    }
}
