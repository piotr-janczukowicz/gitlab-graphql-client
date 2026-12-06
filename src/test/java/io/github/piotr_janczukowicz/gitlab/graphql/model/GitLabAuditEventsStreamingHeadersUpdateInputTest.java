package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsStreamingHeadersUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenHeaderIdIsNull() {
        final GitLabAuditEventsStreamingHeadersUpdateInputBuilder builder =
                GitLabAuditEventsStreamingHeadersUpdateInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingHeadersUpdateInput())
                        .headerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headerId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsStreamingHeadersUpdateInput input =
                GitLabAuditEventsStreamingHeadersUpdateInputBuilder.builder()
                        .headerId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("headerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsStreamingHeadersUpdateInput input =
                GitLabAuditEventsStreamingHeadersUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .headerId("x")
                        .key("x")
                        .value("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("headerId", "x"),
                        entry("key", "x"),
                        entry("value", "x"),
                        entry("active", true));
    }
}
