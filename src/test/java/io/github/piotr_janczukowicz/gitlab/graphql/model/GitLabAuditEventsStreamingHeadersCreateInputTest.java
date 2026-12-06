package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabAuditEventsStreamingHeadersCreateInputTest {

    private static GitLabAuditEventsStreamingHeadersCreateInputBuilder valid() {
        return GitLabAuditEventsStreamingHeadersCreateInputBuilder.builder(
                ModelCatalogFixtures.auditEventsStreamingHeadersCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("key", valid().key(null)),
                Arguments.of("value", valid().value(null)),
                Arguments.of("destinationId", valid().destinationId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAuditEventsStreamingHeadersCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsStreamingHeadersCreateInput input =
                GitLabAuditEventsStreamingHeadersCreateInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .destinationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"), entry("destinationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsStreamingHeadersCreateInput input =
                GitLabAuditEventsStreamingHeadersCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .key("x")
                        .value("x")
                        .destinationId("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("key", "x"),
                        entry("value", "x"),
                        entry("destinationId", "x"),
                        entry("active", true));
    }
}
