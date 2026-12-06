package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoUserFeedbackInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAiMessageIdIsNull() {
        final GitLabDuoUserFeedbackInputBuilder builder = GitLabDuoUserFeedbackInputBuilder.builder(
                        ModelCatalogFixtures.duoUserFeedbackInput())
                .aiMessageId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("aiMessageId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDuoUserFeedbackInput input =
                GitLabDuoUserFeedbackInputBuilder.builder().aiMessageId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("aiMessageId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDuoUserFeedbackInput input = GitLabDuoUserFeedbackInputBuilder.builder()
                .clientMutationId("x")
                .aiMessageId("x")
                .trackingEvent(GitLabTrackingEventInputBuilder.builder()
                        .action("x")
                        .category("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("aiMessageId", "x"),
                        entry("trackingEvent", Map.ofEntries(entry("action", "x"), entry("category", "x"))));
    }
}
